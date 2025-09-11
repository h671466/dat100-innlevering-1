import javax.swing.JOptionPane;

public class O2 {
  public static void main(String[] args) {


    int mengdeStudenter = 0;
    boolean gyldigMengde = false;

    //velg antall studenter istedenfor bare 10 :)
    while (!gyldigMengde) {
      try {
        mengdeStudenter = Integer.parseInt(JOptionPane.showInputDialog("Skriv inn antall studenter"));
        if (mengdeStudenter < 0) {
          throw new Exception("Bad number :(");
        }
        gyldigMengde = true;

      } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Venligst skriv inn ett gyldig nummer",
            "ERROR", JOptionPane.ERROR_MESSAGE);
      }
    }

    for (int student = 0; student < mengdeStudenter; student++) {

      boolean gyldigPoengsum = false;
      int poengsum = 0;
      while (!gyldigPoengsum) {
        try {
          poengsum = Integer.parseInt(JOptionPane.showInputDialog("Skriv inn poengsum"));
          if (!(100 >= poengsum && poengsum >= 0)) {
            throw new Exception("Bad number :(");
          }
          gyldigPoengsum = true;

        } catch (Exception e) {
          JOptionPane.showMessageDialog(null, "Venligst skriv en gyldig poengsum",
              "ERROR", JOptionPane.ERROR_MESSAGE);
        }
      }

      String karakter = null;

      if (poengsum <= 39) {
        karakter = "F";
      } else if (poengsum <= 49) {
        karakter = "E";
      } else if (poengsum <= 59) {
        karakter = "D";
      } else if (poengsum <= 79) {
        karakter = "C";
      } else if (poengsum <= 89) {
        karakter = "B";
      } else if (poengsum <= 100) {
        karakter = "A";
      }

      //skriv ut i konsoll og eget vindu
      System.out.println("student " + (student + 1) +": " + karakter);
      JOptionPane.showMessageDialog(null, ("student " + (student + 1) +": " + karakter),
          "karakter", JOptionPane.PLAIN_MESSAGE);

    }
  }
}