public class App {
    public static void main(String[] args) throws Exception {
        int[][] num = new int[3][6];

        //Asignar valores al array
        num[0][0] = 0;
        num[0][1] = 30;
        num[0][2] = 2;
        num[0][3] = 0;
        num[0][4] = 0;
        num[0][5] = 5;

        num[1][0] = 75;
        num[1][1] = 0;
        num[1][2] = 0;
        num[1][3] = 0;
        num[1][4] = 0;
        num[1][5] = 0;

        num[2][0] = 0;
        num[2][1] = 0;
        num[2][2] = -2;
        num[2][3] = 9;
        num[2][4] = 0;
        num[2][5] = 11;

        //MOstrar encabezado 
        System.out.print("Array num      ");
        for(int i = 0; i < num[0].length; i++){
            System.out.printf("Columna %d   ", i);
        }
        System.out.println();

        //Mostrar array en formato tabla
        for(int j = 0; j < num.length; j++){
            System.out.printf("Fila %d         ",j);
            for(int i = 0; i < num[j].length; i++){
                System.out.printf("%10d   ", num[j][i]);
            }
            System.out.println();
        }
    }
}
