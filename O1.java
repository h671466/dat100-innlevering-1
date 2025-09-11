import javax.swing.JOptionPane;

public class O1 {
  public static void main(String[] args) {

    boolean gyldigNummer = false;
    double lønn = 0;
    while (!gyldigNummer) {
      try {
        lønn = Double.parseDouble(JOptionPane.showInputDialog("Skriv inn bruttolønn"));
        gyldigNummer = true;
      } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Venligst skriv ett gyldig nummer",
            "ERROR", JOptionPane.ERROR_MESSAGE);
      }
    }

    double skatt = 0;

    //Kan også regnes ut ett steg av gangen men dersom all skatten under trinnet alltid er samme dersom du oppnår det
    //har jeg valgt å kode det inn
    if (lønn < 217400) {
      //hello :3
    } else if (lønn <= 306050 && lønn >= 217401) {
      skatt = (lønn - 217400) * 0.017;
    } else if (lønn <= 697150 && lønn >= 306051) {
      skatt = ((lønn - 306050) * 0.040) + 1507;
    } else if (lønn <= 942400 && lønn >= 697151) {
      skatt = ((lønn - 697150) * 0.137) + 17151;
    } else if (lønn <= 1410750 && lønn >= 942401) {
      skatt = ((lønn - 942400) * 0.167) + 50750.25;
    } else if (lønn >= 1410751) {
      skatt = ((lønn - 1410750) * 0.177) + 128964.7;
    }


    JOptionPane.showMessageDialog(null, skatt + "kr", "mengde trinnskatt",
        JOptionPane.PLAIN_MESSAGE);

  }
}
