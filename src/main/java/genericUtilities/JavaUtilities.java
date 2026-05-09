package genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtilities {

    // For input type="date" fields
    public String expectedDate() {
        Date d = new Date();
        SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd"); // IMPORTANT
        Calendar cal = Calendar.getInstance();
        cal.setTime(d);
        cal.add(Calendar.DAY_OF_MONTH, 30); // add 30 days
        return sim.format(cal.getTime());
    }

    public String currentDate() {
        Date d = new Date();
        SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
        return sim.format(d);
    }

    public int randomNumber() {
        Random r = new Random();
        return r.nextInt(1000);
    }

    public String randomAlphabet() {
        Random r = new Random();
        char upper = (char) ('A' + r.nextInt(26));
        return "" + upper;
    }
}