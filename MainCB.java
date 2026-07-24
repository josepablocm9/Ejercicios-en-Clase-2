public class MainCB {
    public static void main(String[] args) {

        Cuentabancaria cuenta1 =
            new Cuentabancaria("Jaime", "02957", 1259.76);
            System.out.println("  CUENTA BANCARIA 1 ");
            System.out.println("Saldo en Cuenta Q: "+ cuenta1.consultarSaldo());
        
        Cuentabancaria cuenta2 = 
            new Cuentabancaria("Sofía", "58902", 700.25);
            System.out.println("  CUENTA BANCARIA 2 ");
            System.out.println("Saldo en Cuenta Q: "+ cuenta2.consultarSaldo());
        

        cuenta1.depositar(300);
        cuenta2.depositar(250);

        if(cuenta1.retirar(500)){
            System.out.println("Retiro exitoso en cuenta 1");

        } else {
            System.out.println("Fondos insuficientes en cuenta 1");
        }

        if (cuenta2.retirar(1000)) {
            System.out.println("Retiro exitoso en cuenta 2");
        } else {
            System.out.println("Fondos insuficientes en cuenta 2");
        }

        for(int i = 0; i < 3; i++){
            cuenta1.depositar(100);
        }

        System.out.println();

        System.out.println("Saldo final cuenta 1 Q:  " + cuenta1.consultarSaldo());

        System.out.println("Saldo final en cuenta 2 Q: " + cuenta2.consultarSaldo());

    }
}
