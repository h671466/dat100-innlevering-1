import javax.swing.*;

public class O3 {
  public static void main(String[] args) {

    int n = 0;
    boolean gyldigMengde = false;

    while (!gyldigMengde) {
      try {
        n = Integer.parseInt(JOptionPane.showInputDialog("Skriv inn ett heltall"));
        if (n < 0) {
          throw new Exception("Bad number :(");
        }
        gyldigMengde = true;

      } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Venligst skriv inn ett gyldig heltall",
            "ERROR", JOptionPane.ERROR_MESSAGE);
      }
    }

    int resultat = 1;
    for (int i = 0; i<n;){
      i++;
      resultat = resultat * i;
      System.out.println(resultat);
    }
    JOptionPane.showMessageDialog(null, n + "! = " + resultat, "n!",
        JOptionPane.PLAIN_MESSAGE);

  }
}