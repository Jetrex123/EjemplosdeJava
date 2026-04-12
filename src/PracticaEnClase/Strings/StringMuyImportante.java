package PracticaEnClase.Strings;

public class StringMuyImportante {
    public static void main(String[] args) {
        String x = "Hello";
        int numChars = x.length();
        System.out.printf("El largo de la palabra %s és de %d carácteres.\n", x, numChars);

        int i = 3;
        char c1 = x.charAt(i);
        System.out.printf("La letra %d de %s es %c.\n", i, x, c1);

        for (i = 0; i < numChars; i = i + 1) {
            System.out.printf("%d : %c. \n", i, x.charAt(i));
        }
        int j = x.length() - 1;
        while (j >= 0) {
            System.out.printf("%d : %c. \n", j, x.charAt(j));
            j--;
        }
        int As = 0;
        for (i = 0; i < numChars; i = i + 1) {
            if (x.charAt(i) == 'a' || x.charAt(i) == 'A') {
                As = As + 1;
            }
            System.out.printf("La cantidad de a que contiene esta palabra es de %d.\n", As);
        }
        if (x.charAt(0) == 'a' || x.charAt(0) == 'e' || x.charAt(0) == 'i' || x.charAt(0) == 'o' || x.charAt(0) == 'u') {
            System.out.println("Tu palabra empieza por vocal.\n");
        } else {
            System.out.println("Tu palabra no comienza por vocal.\n");
        }
        boolean capicua = true;
        for (i = 0; i < x.length() / 2; i++) {
            if (x.charAt(i) != x.charAt(x.length() - i - 1)) {
                capicua = false;
                break;
            }
            System.out.printf("%s es capicua: %b.\n", x, capicua);
        }
        String s1= "AMAYA", s2= "";
        for (i=0;i<s1.length();i++){
            if (s1.charAt(i)=='A'){
                s2+='E';
            }
            else{
                s2+= s1.charAt(i);
            }
            System.out.printf("%s sin A es %s.\n", s1, s2);
        }
       String xMaj = x.toUpperCase();
        System.out.printf("%s en mayusculas es %s.\n", x, xMaj);

        String xMin = x.toLowerCase();
        System.out.printf("%s en minúsculas es %s.\n", x, xMin);

        String m = "analfabeto";
        int p1 = m.indexOf("fa");
        System.out.printf("fa se encuentra a %d de %s.\n", p1, m);

        int p2 = m.lastIndexOf("a");
        System.out.printf("La última a se encuentra a %d de %s.\n", p2, m);

        String trozo1 = m.substring(2);
        System.out.printf("El trozo de %s es %s.\n", m, trozo1);

        String trozo2 = m.substring(2,6);
        System.out.printf("El trozo de %s es %s.\n", m, trozo2);

        String NombreCompleto = "Jeremías Zanardi Baldi";
        int Espacio1 = NombreCompleto.indexOf(" ");
        int Espacio2 = NombreCompleto.lastIndexOf(" ");
        String Nombre = NombreCompleto.substring(0,Espacio1) ;
        String Apellido1 = NombreCompleto.substring(Espacio1+1,Espacio2) ;
        String Apellido2 = NombreCompleto.substring(Espacio2+1);
        System.out.printf("%s, %s, %s.\n", Nombre, Apellido1, Apellido2);

        String texto = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Aliquam non sollicitudin dui, sed porta quam. Suspendisse eu euismod est, nec congue elit. Fusce ex orci, bibendum a placerat a, aliquet ac purus. Pellentesque venenatis finibus odio vitae lobortis. Nulla faucibus urna at ligula rhoncus viverra. Vestibulum odio felis, rutrum quis.";
        int p = 1;
        while (texto.indexOf(" ")!=-1){
            p++;
            texto = texto.substring(texto.indexOf(" ")+1);
        }
        System.out.printf("Número de palabras: %d.\n",p);

        String q = "ANACARDO";
        String q2 = q.replace('A', 'E');
        System.out.printf("%s sin As es %s.\n",q, q2);

        String a = "Hello", b = "Word";
        String ab = a.concat(b);
        System.out.printf(ab);
}
}