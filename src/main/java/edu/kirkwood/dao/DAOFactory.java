package edu.kirkwood.dao;

import edu.kirkwood.dao.flower.FlowerDAO;

import java.io.InputStream;
import java.util.Properties;

public class DAOFactory {

    private static final Properties props = new Properties();

    static {
        try (InputStream input = DAOFactory.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                System.out.println("Unable to find application.properties");
            }
            props.load(input);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static Object getMyDAO() {
        String sourceType = props.getProperty("datasource.type");
        String apiURL = "";
        switch (sourceType.toUpperCase()) {
            case "FLOWERS":
                apiURL = props.getProperty("flowers");
                if (apiURL == null){
                    throw new IllegalArgumentException("Flowers API URL is not configured in application.properties");
                }
                return new FlowerDAO(apiURL);
            default:
                throw new IllegalArgumentException("Invalid data source type specified: " + sourceType);
        }
    }
}