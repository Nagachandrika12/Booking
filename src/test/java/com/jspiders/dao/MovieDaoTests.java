package com.jspiders.dao;

import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.CertificateType;
import com.jspiders.enums.MovieStatus;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Scanner;

public class MovieDaoTests {

    public static void main(String[] args) {
        // testAddMovie();
        getMovieByStatus();
    }

    public static void getMovieByStatus(){
        System.out.println("get the movie by status");
        try {

            MovieDaoImpl movieDao = new MovieDaoImpl();

            MovieEntity movieEntity = new MovieEntity();
            System.out.println("starts");

            Configuration config = new Configuration();
            config.configure("hibernate.cfg.xml");

            SessionFactory sessionFactory = config.buildSessionFactory();
            System.out.println("sessionFactory created..");

            //get session from session factory
            Session session = sessionFactory.openSession();//connect to db
            System.out.println("session created..");
            Scanner scanner=new Scanner(System.in);

            //logics FROM Entity ref WHERE ref.dataMember = value;
            String selectMovieByName_HQL2 = "FROM MovieEntity mv WHERE mv.status = :status";
            Query<MovieEntity> query = session.createQuery(selectMovieByName_HQL2, MovieEntity.class);

            System.out.println("enter movie status to search");
            String status=scanner.next();
            query.setParameter("status",MovieStatus.valueOf(status));
            List<MovieEntity> movie = query.getResultList();
            for (int i=0;i< movie.size();i++){
                MovieEntity mv=movie.get(i);
                System.out.println(mv);
            }


            System.out.println("✅ADD MOVIE Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD MOVIE Test FAILED");
            ex.printStackTrace();
        }
    }
    public static void testAddMovie()
    {
        System.out.println("Testing ADD Movie");
        try {

            MovieDaoImpl movieDao = new MovieDaoImpl();

            MovieEntity movieEntity = new MovieEntity();
            movieEntity.setTitle("Movie-1");
            movieEntity.setCertification(CertificateType.A);
            movieEntity.setLanguage("ENG");
            movieEntity.setDuration(120);
            movieEntity.setStatus(MovieStatus.AVAILABLE);

            movieDao.addMovie(movieEntity);

            System.out.println("✅ADD MOVIE Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD MOVIE Test FAILED");
            ex.printStackTrace();
        }
    }

}