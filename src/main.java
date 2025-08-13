import java.util.Scanner;
public class main {

    
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.println("digite la nota 1");
        double nota1= leer.nextDouble();
        
         System.out.println("digite la nota 2");
        double nota2= leer.nextDouble();
        
         System.out.println("digite la nota 3");
        double nota3= leer.nextDouble();
        
        
        double p1= nota1*0.30;
        double p2= nota2*0.30;
        double p3= nota3*0.40;
        
        double nf= p1+p2+p3;
        
        System.out.println("la nota final es :" + nf);
        
        if(nf>=1 && nf<=1.9){
            System.out.println("deficiente");
        }else if(nf>=2 && nf<=2.9){
            System.out.println("insuficiente");                
        }else if(nf>=3 && nf<=3.9){
            System.out.println("aceptable");
        }else if(nf>=4.0 && nf<=5.0){
            System.out.println("destacado");
        }
        
        
           
        
        
    }
    
}
