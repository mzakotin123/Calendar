package Calendar;

public class Calendar {
    public enum Day {
        MONTAG, DIENSTAG, MITTWOCH, DONNERSTAG, FREITAG, SAMSTAG, SONNTAG;
    }

    public enum Month {
        JANUAR(31), FEBRUAR(28), MAERZ(31), APRIL(30),
        MAI(31), JUNI(30), JULI(31), AUGUST(31),
        SEPTEMBER(30), OKTOBER(31), NOVEMBER(30), DEZEMBER(31);

        private int nDays;


        Month(int nDays) {
            this.nDays = nDays;
        }

        public int getDays() {
            return nDays;
        }
    }
    
    public static String[] header = {"Mo", "Di", "Mi", "Do", "Fr", "Sa", "So"};
    public static String[][] data = new String[6][7];

    public static boolean isLeapYear(int Year) {
        return (Year % 4 == 0 && Year % 100 != 0) || (Year % 400 == 0);
    }

    public static int getDayOfMonth(int eDay, int eMonth, int eYear) throws IllegalArgumentException {

        int k = eYear % 100;
        int j = (eYear - k) / 100;



        if (eYear == 1582 && eMonth == 10 && eDay < 15 && eDay > 4) {

            throw new IllegalArgumentException("SpecialException, dieser Tag existiert nicht");
        }

        if (eYear > 1582 || eYear == 1582 && (eMonth == 10 && eDay >= 15 || eMonth >=11)) {
            if (eMonth == 2) {
                k--;
                eMonth = 14;
            }
            if (eMonth == 1) {
                k--;
                eMonth = 13;
            }
            return((eDay + (eMonth + 1) * 13 / 5) + (k) + (k / 4) + (j / 4) - 2 * j) % 7; // gregorianischer

        }


        if (eMonth == 2) {
            k--;
            eMonth = 14;
        }
        if (eMonth == 1) {
            k--;
            eMonth = 13;
        }
        return ((eDay + (eMonth + 1) * 13 / 5) + (k) + (k / 4) + 5 - j) % 7; // julianischer Kalender

    }

    public static void printCalendar(int eDay, int eMonth, int eYear) {
        int dayOne;
        int dayTotal = Month.values()[eMonth - 1].getDays();
        int daysToPrint;
        int tage = 1;
        boolean leertage = true;

        System.out.println("Kalender für " + Month.values()[eMonth - 1] + " " + eYear);
        System.out.println("Mo Di Mi Do Fr Sa So");
        if (eMonth == 10 && eYear == 1582) { // sonderfall Oktober 1582, Umstellung Kalender
            for (int i = 1; i <= 31; i++) {
                if (i < 5 || i > 14) {
                    System.out.printf("%2d ", i);
                    if (i > 5 && (i - 10) % 7 == 0) {
                        System.out.println();
                    }
                }
            }
            return;
        }

        if (eMonth == 2) {
            if (isLeapYear(eYear))
                dayTotal++;
        }
        dayOne = getDayOfMonth(1, eMonth, eYear);
        dayOne = (dayOne+5) % 7;

        daysToPrint = dayTotal;

        while (dayTotal > 0) {
            for (int i = 0; i < 7; i++) {
                if (dayOne > 0 && leertage) {
                    System.out.print("   ");
                    dayOne--;
                } else if (tage <= daysToPrint) {
                    leertage = false;
                    System.out.printf("%2d ", tage);
                    tage++;
                    dayTotal--;
                }
            }
            System.out.println();
        }

    }

    public static int getFirstDayOfMonth(int eMonth, int eYear) {
        return getDayOfMonth(1, eMonth, eYear);

    }

    /*public static void main(String[] args) {
        //int monatszahl = Month.MAERZ.ordinal();
        System.out.println(getDayOfMonth(4, 10, 1582));
        System.out.println(("-").repeat(27));
        for(int i=1; i<=12; i++) {
            printCalendar(1,i, 1582);
            System.out.println(("-").repeat(27));
        }
    }*/
    
    public static void fillTable(int eMonth, int eYear) {
    	 int dayOne;
         int dayTotal = Month.values()[eMonth - 1].getDays();
         int daysToPrint;
         int tage = 1;
         boolean leertage = true;
         int rowCount = 0;
         
         if (eMonth == 10 && eYear == 1582) { // Sonderfall Oktober 1582, Umstellung Kalender
             for (int i = 1; i <= 31; i++) {
                 if (i < 5 || i > 14) {
                     data[rowCount][i % 7] = Integer.toString(i);
                     if (i > 5 && (i - 10) % 7 == 0) {
                    	 rowCount++;
                     }
                 }
             }
             return;
         }

         if (eMonth == 2) {
             if (isLeapYear(eYear))
                 dayTotal++;
         }
         dayOne = getDayOfMonth(1, eMonth, eYear);
         dayOne = (dayOne+5) % 7;

         daysToPrint = dayTotal;
         rowCount = 0;
         
         for(int r=0; r<6; r++) {
        	 for(int c=0; c<7; c++) {
        		 data[r][c] = "";
        	 }
         }
         
         while (dayTotal > 0) {
             for (int i = 0; i < 7; i++) {
                 if (dayOne > 0 && leertage) {
                     //System.out.print("   ");
                     dayOne--;
                 } else if (tage <= daysToPrint) {
                     leertage = false;
                     data[rowCount][i] = Integer.toString(tage);
                     tage++;
                     dayTotal--;
                 }
             }
             rowCount++;
         }
    }
    
    
}
