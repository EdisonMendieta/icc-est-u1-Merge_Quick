public class App {
    public static void main(String[] args) {
        int opcion;
        boolean pasos;
        String texto;
        int[] numeros = {5, 10, 20, 2, 40, 33, 7, 22, 4, 39, 1};

        View menu = new View();
        Merge ms = new Merge();
        Quick qs = new Quick();
        
        while (true) {
            
            menu.showMenu();
            opcion = menu.inputOpcion(3);

            if (opcion==3){
                System.out.println("\nAdios");
                System.exit(0);
            }

            menu.showPasos();

            if (menu.inputOpcion(3) == 1){
                pasos = true;
                texto = "con pasos";
            }else {
                pasos = false;
                texto = "sin pasos";
            }

            System.out.println("=== ORDEN ORIGINAL ===");
            menu.printArray(numeros);

            switch(opcion){
                case 1:
                    System.out.println("\n --- MERGE SORT ("+ texto +") ---");
                    ms.mergeSort(numeros, 0, numeros.length - 1,pasos);

                    System.out.println("\nArreglo ordenado:");
                    menu.printArray(numeros);    
                    break;
                case 2:
                    System.out.println("\n --- QUICK SORT ("+ texto +") ---");
                    qs.quickSort(numeros,0,numeros.length - 1,pasos);
                    System.out.println("\nArreglo ordenado:");
                    menu.printArray(numeros);  
                    break;
                case 3:
                    System.out.println("\nAdios");
                    System.exit(0);
                    break;
                default:
                    break;

            }
        }
    }
    
}
