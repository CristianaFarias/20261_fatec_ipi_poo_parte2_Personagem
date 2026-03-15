import java.util.Random;
public class JogoV2 {
    public static void main(String[] args) throws Exception {
        var gerador = new Random();

        var p1 = new Personagem("Breno");
        var p4 = new Personagem();
        
        var p2 = new Personagem("Gustavo", 5, 9, 2);
        var p3 = new Personagem("Matilde", 5, 5, 5);

        while(true){
            var oQueFazer = gerador.nextInt(1, 4);
            switch (oQueFazer){
                case 1: 
                    p1.cacar();
                    break;
                case 2:
                    p1.comer();
                    break;
                case 3:
                    p1.dormir();
                    break;
            }

            switch (oQueFazer){
                case 1:
                    p2.cacar();
                    break;
                case 2:
                    p2.comer();
                    break;
                case 3:
                    p2.dormir();
                    break;
            }
        
            oQueFazer = gerador.nextInt(1, 11);
            switch (oQueFazer){
                case 1, 2, 3, 4, 5, 6:
                    p3.comer();
                    break;
                case 7:
                case 8:
                    p3.cacar();
                    break;
                case 9, 10:
                    p3.dormir();
                    break;
            }
            System.out.println(p1);
            System.out.println(p2);
            System.out.println(p3);
            System.out.println ("===========================");
            Thread.sleep(8000);
        }
    
    }
    
}
