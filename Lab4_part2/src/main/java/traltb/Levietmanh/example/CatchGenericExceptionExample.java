package traltb.Levietmanh.example;

import java.util.logging.Level;
import java.util.logging.Logger;


public class CatchGenericExceptionExample {
    private static final Logger logger =
            Logger.getLogger(CatchGenericExceptionExample.class.getName());

    public static void main(String[] args) {
        String s = null;

        if (s == null) {
            logger.warning("Input string 's' is null");
            return;
        }

        try {
            logger.log(Level.INFO, "Length = {0}", s.length());
        } catch (RuntimeException ex) {
            logger.log(Level.SEVERE, "Unexpected error while computing length", ex);
        }
    }
}
