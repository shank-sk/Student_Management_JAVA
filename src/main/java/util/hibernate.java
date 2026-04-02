package util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.function.Consumer;
import java.util.function.Function;

public class hibernate {
  private static final SessionFactory sessionFactory;

  static {
    try {
      sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    } catch (Throwable ex) {
      System.err.println("Initial SessionFactory creation failed." + ex);
      throw new ExceptionInInitializerError(ex);
    }
  }

  public static SessionFactory getSessionFactory() {
    return sessionFactory;
  }

  public static <T> T executeInTransaction(Function<Session, T> action) {
    Transaction tx = null;
    try (Session session = sessionFactory.openSession()) {
      tx = session.beginTransaction();
      T result = action.apply(session);
      tx.commit();
      return result;
    } catch (Exception e) {
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }
  }

  public static void executeInTransactionVoid(Consumer<Session> action) {
    executeInTransaction(session -> {
      action.accept(session);
      return null;
    });
  }

  public static <T> T executeInSession(Function<Session, T> action) {
    try (Session session = sessionFactory.openSession()) {
      return action.apply(session);
    }
  }

  public static void executeInSessionVoid(Consumer<Session> action) {
    executeInSession(session -> {
      action.accept(session);
      return null;
    });
  }

  public static void shutdown() {
    getSessionFactory().close();
  }
}
