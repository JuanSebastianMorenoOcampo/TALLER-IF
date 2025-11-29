import java.util.Scanner;

    public static void main() {
        Scanner lector = new Scanner(System.in);

        //Ejercicio numero 1
        System.out.println("Ingrese la edad: ");
        int edad = lector.nextInt();
        if (edad >= 13){
            System.out.println("Puedes entrar a la pelicula para mayores de 13 años \n" );
        } else {
            System.out.println("No puedes entrar, elige una apta para tu edad \n");
        }

        //Ejercicio numero 2
        System.out.println("Ingresa un numero entero: ");
        int n = lector.nextInt();
        if (n % 2 == 0){
            System.out.println("El numero es PAR. \n");
        } else {
            System.out.println("El numero es IMPAR. \n");
        }

        //Ejercicio numero 3
        System.out.println("Define la hora (0-23): ");
        int hora = lector.nextInt();
        if (hora >= 6 && hora < 12){
            System.out.println("¡Buenos dias! \n");
        } else if (hora >= 12 && hora < 18) {
            System.out.println("¡Buenas tardes! \n");
        } else if (hora >= 18 && hora <= 23 || hora < 6) {
            System.out.println("¡Buenas noches! \n");
        } else {
            System.out.println("Hora no válida. \n");
        }

        //Ejercicio numero 4
        System.out.println("¿Eres VIP? (true or false): ");
        boolean esVIP = lector.nextBoolean();
        System.out.println("¿Tienes cupón? (true or false): ");
        boolean tieneCupon = lector.nextBoolean();

        if (esVIP || tieneCupon){
            System.out.println("Se aplica descuento. \n");
        } else {
            System.out.println("Precio regular. \n");
        }

        //Ejercicio numero 5
        System.out.println("¿Tienes membresia premium? (true or false):");
        boolean esPremium = lector.nextBoolean();
        System.out.println("Monto de la compra: ");
        float monto = lector.nextFloat();

        if (esPremium || monto >= 50){
            System.out.println("Envio gratis. \n");
        } else {
            System.out.println("Envio con costo. \n");
        }
        lector.nextLine();

        //Ejercicio numero 6
        System.out.println("Ingresa la contraseña: ");
        String claveIngresada = lector.nextLine();
        String claveCorrecta = "Secreto123";

        if (claveIngresada.equals(claveCorrecta)){
            System.out.println("Acceso concedido. \n");
        } else {
            System.out.println("Acceso denegado. \n");
        }

        //Ejercicio numero 7
        System.out.println("Ingresa la edad: ");
        int age = lector.nextInt();

        if (age < 16){
            System.out.println("No cumple los requisitos. \n");
        } else if (age >= 16) {
            System.out.println("¿Aprobó examen teórico? (True or false): ");
            boolean aproboExamen = lector.nextBoolean();

            if (aproboExamen){
                System.out.println("Licencia habilitada. \n");
            } else {
                System.out.println("No cumple los requisitos. \n");
            }
        } else {
            System.out.println("No cumple los requisitos. \n");
        }

        //Ejercicio numero 8
        System.out.println("Ingrese la temperatura");

        float temperatura = lector.nextFloat();

        if (temperatura < 10){
            System.out.println("Frío. \n");
        } else if (temperatura <= 25){
            System.out.println("Agradable. \n");
        } else {
            System.out.println("Caluroso. \n");
        }

        //Ejercicio numero 9
        System.out.println("¿Tiene licencia? (true or false): ");
        boolean tieneLicencia = lector.nextBoolean();

        if (!tieneLicencia){
            System.out.println("No puede aplicar. \n");
        } else {
            System.out.println("¿Está vigente? (true or false): ");
            boolean estaVigente = lector.nextBoolean();

            if (!estaVigente){
                System.out.println("No puede aplicar. \n");
            } else {
                System.out.println("¿Cumple con la categoría? (true or false): ");
                boolean cumpleCategoria = lector.nextBoolean();
                if (!cumpleCategoria){
                    System.out.println("No puede aplicar. \n");
                }else {
                    System.out.println("Puede aplicar a la vacante. \n");
                }
            }
        } lector.nextLine();

        //Ejercicio numero 10
        System.out.println("Ingresa el color del semáforo: ");
        String ColorSemaforo = lector.nextLine();
        boolean estadoSemaforo = true;
        if (estadoSemaforo){
            if (ColorSemaforo.equalsIgnoreCase("Verde")){
                System.out.println("puede avanzar. \n");
            } else if (ColorSemaforo.equals("rojo")){
                System.out.println("detenerse. \n");
            } else if (ColorSemaforo.equals("amarillo")) {
                System.out.println("Alistarse... atento \n");
            } else {
                System.out.println("El semaforo esta averiado. \n");
            }
        }else {
            System.out.println("esta apagado. \n");
        }

        //Ejercicio numero 11
        System.out.println("Ingresa tu edad: ");
        int Age = lector.nextInt();


        if (Age >= 18) {
            System.out.println("Ingrese la cantidad de cupos disponibles");
            int cuposDisponibles = lector.nextInt();
            if (cuposDisponibles > 0){
                System.out.println("Registro exitoso, ¡Bienvenido al evento!");
                cuposDisponibles--;
                System.out.println("Cupos restantes: " + cuposDisponibles + "\n");
            } else{
                System.out.println("no hay cupos disponibles. \n");
            }
        } else{
            System.out.println("No puede registrarse, debe ser mayor de edad. \n");
        }lector.nextLine();

        //Ejercicio numero 12
        String envioCorrecto = "express";
        System.out.println("Elige el modo de envio: ");
        String modoEnvio = lector.nextLine();

        if (modoEnvio.equals(envioCorrecto)){
            System.out.println("Ingresa su saldo actual: ");
            float saldo = lector.nextFloat();
            if (saldo > 100){
                System.out.println("Tu envio sera modo express. \n");
            }   else {
                System.out.println("El envio será estándar. \n");
            }
        } else {
            System.out.println("Modo de envio no encontrado. \n");
        }

        //Ejercicio numero 13
        String userCorrecto = "Usuario123";
        System.out.println("ingresa tu usuario: ");
        String user = lector.nextLine();
        int intentosFallidos = 3;

        if (!user.equals(userCorrecto)) {
            System.out.println("Usuario incorrecto, vuelve a intentar: ");
            intentosFallidos--;
            System.out.println("Te queda " + intentosFallidos + " intentos. ");
            user = lector.nextLine();
            if (!user.equals(userCorrecto)) {
                System.out.println("Usuario incorrecto, vuelve a intentar: ");
                intentosFallidos--;
                System.out.println("Te queda " + intentosFallidos + " intentos. ");
                user = lector.nextLine();
                if (user.equals(userCorrecto)){
                    System.out.println("Usuario correcto, bienvenido al sistema. \n");
                } else {
                    System.out.println("Usuario bloqueado por intentos fallidos. \n");
                }

            } else if (user.equals(userCorrecto)){
                System.out.println("Usuario correcto, bienvenido al sistema. \n");
            }
        } else if (user.equals(userCorrecto)){
            System.out.println("Usuario correcto, bienvenido al sistema. \n");
        }

        //Ejercicio numero 14
        System.out.println("Ingrese el clima del dia de hoy (Lluvioso, soleado o nublado): ");
        String clima = lector.nextLine();

        if (clima.equalsIgnoreCase("Lluvioso") || clima.equalsIgnoreCase("con lluvia")) {
            System.out.println("Te recomiendo ir con paraguas. \n");
        } else if (clima.equalsIgnoreCase("soleado") || clima.equalsIgnoreCase("con sol")) {
            System.out.println("Te recomiendo ir con bloqueador. \n");
        } else if (clima.equalsIgnoreCase("nublado") || clima.equalsIgnoreCase("con nubes")) {
            System.out.println("Te recomiendo ir con chaqueta ligera. \n");
        } else {
            System.out.println("clima no registrado en el sistema. \n");
        }

        //Ejercicio numero 15
        System.out.println("Ingresa tu usuario/alias de red social: ");
        String alias = lector.nextLine();
        int longiMin = 4;
        int longiMax = 15;

        if (alias.startsWith("@")) {
            if (alias.length()>longiMin && alias.length()<longiMax){
                System.out.println("Usuario/alias valido, registro aceptado. \n");
            } else {
                System.out.println("Usuario/alias no invalido: la longitud debe estar entre 4 y 15 caracteres. \n");
            }
        } else {
            System.out.println("Usuario/alias invalido: debe contener el caracter @. \n");
        }

        //Ejercicio numero 16
        System.out.println("Indica que mascota traes (perro, otra mascota): ");
        String mascota = lector.nextLine();

        if (mascota.equalsIgnoreCase("perro")){
            System.out.println("Hay parque, camino disponible. \n");
        } else if (mascota.equalsIgnoreCase("otra mascota")){
            System.out.println("Bienvenido, estarás en la zona comun. \n");
        } else {
            System.out.println("Sin restricciones. \n");
        }

        //Ejercicio numero 17
        System.out.println("Ingresa la carga de tu bateria: ");
        int bateria = lector.nextInt();

        if (bateria < 20) {
            System.out.println("Te sugiero colocar a cargar el dispositivo. \n");
        } else if (bateria > 20 && bateria < 80) {
            System.out.println("Tienes bateria suficiente, sigue usandolo. \n");
        } else {
            System.out.println("Bateria alta. \n");
        }

        //Ejercicio numero 18
        System.out.println("Por favor, ingresa tu multa pendiente: ");
        double multaPendiente = lector.nextDouble();

        if (multaPendiente > 0) {
            System.out.println("Tu prestamo ha sido denegado. \n");
        } else {
            System.out.println("Felicitaciones, tu prestamo ha sido permitido \n" +
                    "Recuerda que tienes solo 7 dias de prestamo. \n");
        }

        //Ejercicio numero 19
        System.out.println("Escribe un comentario: ");
        String msj = lector.nextLine();

        if (msj.contains("spoiler")){
            System.out.println("Advertencia de palabra prohibida. \n");
        } else {
            System.out.println(msj);
        }

        //Ejercicio numero 20
        System.out.println("¿Te encuentras de noche? (true or false): ");
        boolean esDeNoche = lector.nextBoolean();
        System.out.println("¿Tienes la puerta abierta? (true or false): ");
        boolean puertaAbierta = lector.nextBoolean();

        if (esDeNoche && puertaAbierta) {
            System.out.println("Asegura la puerta para estar seguros de la noche. \n");
        } else if (!esDeNoche && puertaAbierta) {
            System.out.println("Esperemos a que llegue la noche, todo esta en orden. \n");
        } else if (esDeNoche && !puertaAbierta) {
            System.out.println("Ya tienes todo en orden con la puerta asegurada, buenas noches. \n");
        } else {
            System.out.println("Todo se encuentra totalmente en orden. \n");
        }

    }
