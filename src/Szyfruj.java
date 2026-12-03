public class Szyfruj {
    public static String szyfrujKwadratem(String slowoDoSzyfrowania){
        String slowozaszyfrowane ="";
        int bok =0;
        while (bok * bok < slowoDoSzyfrowania.length()){
            bok = bok + 1;
        }
        while(slowoDoSzyfrowania.length()<bok*bok){
            slowoDoSzyfrowania = slowoDoSzyfrowania + "_";

        }
        for (int i = 0; i < bok; i++) {
            for (int j = i; j < slowoDoSzyfrowania.length(); j = j + bok){
                {
             slowozaszyfrowane = slowozaszyfrowane + slowoDoSzyfrowania.charAt(j);

                }
            }
        }
        return slowozaszyfrowane;
    }
}
