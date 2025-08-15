package utils;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import dao.EarningsDao;
import dao.StaffDao;
import dao.StudentDao;

import java.io.IOException;

@WebListener
public class InitializationListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Initializing EarnIt...");
        try {
            StaffDao.INSTANCE.load();
            EarningsDao.INSTANCE.load();
//            FormDao.INSTANCE.load();
            StudentDao.INSTANCE.load();
        } catch (IOException e) {
            System.err.println("Error while loading data.");
            e.printStackTrace();
        }
        System.out.println("EarnIt initialized.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Shutting down EarnIt...");
        try {
            StaffDao.INSTANCE.save();
            EarningsDao.INSTANCE.save();
//            FormDao.INSTANCE.save();
            StudentDao.INSTANCE.save();
        } catch (IOException e) {
            System.err.println("Error while saving data.");
            e.printStackTrace();
        }
        System.out.println("EarnIt shutdown.");
    }
}
