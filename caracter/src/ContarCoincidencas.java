public class ContarCoincidencas {
    public static int  contar(String palabra,char caracter){
        if (palabra.isEmpty()){
            return 0;
        }
            char primera=palabra.charAt(0);
            int coincidencias=0;
            if (primera==caracter) {
                coincidencias=1;
            }
            return coincidencias + contar(palabra.substring(1), caracter);
        
    }
    public static void main(String[] args) {
        System.out.print("Las coincidencias fueron: ");
        System.out.println(contar("elefante", 'e'));
    }
}