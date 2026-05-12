import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        ArrayList<sismos> regions = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
       try{
           System.out.println("Introduce la region: ");
           String region = sc.nextLine();
           System.out.println("Introduce el epicentro");
           String epicentro = sc.nextLine();
           System.out.println("Introduce la magnitud");
           float  magnitud = sc.nextFloat();
           sismos a=new sismos(region,epicentro,magnitud);
           regions.add(a);
       }catch(InputMismatchException e){
           System.out.println("Magnitud debe ser float");
       }catch(SismoInvalidoException e){
           System.out.println("No se ingreso un float"+e.getMessage());
       }
        if (!regions.isEmpty()) {
            System.out.println("\nSismos registrados hasta ahora:");
            for (sismos s : regions) {
                System.out.println("Región: " + s.getRegion() + ", Epicentro: " + s.getEpicentro() + ", Magnitud: " + s.getMagnitud());
            }
        }
    }
}
