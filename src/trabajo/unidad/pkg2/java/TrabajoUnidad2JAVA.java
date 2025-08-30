/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajo.unidad.pkg2.java;
import java.util.Scanner;
/**
 *
 * @author Marcos
 */
public class TrabajoUnidad2JAVA {


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
    Scanner input = new Scanner(System.in);
    
    // 1. Verificación de Año Bisiesto.
    // Escribe un programa en Java que solicite al usuario un año y determine si es
    // bisiesto. Un año es bisiesto si es divisible por 4, pero no por 100, salvo
    // que sea
    // divisible por 400.
    // Ejemplo de entrada/salida:
    // Ingrese un año: 2024
    // El año 2024 es bisiesto.
    // Ingrese un año: 1900
    // El año 1900 no es bisiesto.

    // System.out.println("Ingrese un año: ");
    // int year = input.nextInt();
    // if (year % 4 == 0 && year % 100 != 0) {
    // System.out.println("El año " + year + " es bisiesto.");
    // } else if (year % 400 == 0 && year % 4 == 0) {
    // System.out.println("El año " + year + " es bisiesto.");
    // } else {
    // System.out.println("El año " + year + " no es bisiesto.");
    // }

    // FIN ACTIVIDAD 1 //

    // Determinar el Mayor de Tres Números.
    // Escribe un programa en Java que pida al usuario tres números enteros y
    // determine cuál es el mayor.
    // Ejemplo de entrada/salida:
    // Ingrese el primer número: 8
    // Ingrese el segundo número: 12
    // Ingrese el tercer número: 5
    // El mayor es: 12

    // int numeroMayor = 0;
    // for (int i = 0; i < 3; i++) {
    // System.out.println("Ingrese un numero: ");
    // int numero = input.nextInt();
    // if (i == 0) {
    // numeroMayor = numero;
    // } else if (numero > numeroMayor) {
    // numeroMayor = numero;
    // }
    // System.out.println("El numero mayor es: " + numeroMayor);
    // }

    // FIN ACTIVIDAD 2//

    // 3. Clasificación de Edad.
    // Escribe un programa en Java que solicite al usuario su edad y clasifique su
    // etapa de vida según la siguiente tabla:
    // Menor de 12 años: "Niño"
    // Entre 12 y 17 años: "Adolescente"
    // Entre 18 y 59 años: "Adulto"
    // 60 años o más: "Adulto mayor"
    // Ejemplo de entrada/salida:
    // Ingrese su edad: 25
    // Eres un Adulto.
    // Ingrese su edad: 10
    // Eres un Niño.

    // System.out.println("Ingrese su edad: ");
    // int edad = input.nextInt();
    //
    // if (edad < 12){
    // System.out.println("Niño");
    // }else if (edad <= 17){
    // System.out.println("Adolescente");
    // }else if (edad <=59){
    // System.out.println("Adulto");
    // }else{
    // System.out.println("Adulto mayor");
    // }

    // FIN ACTIVIDAD 3 //

    // 4. Calculadora de Descuento según categoría.
    // Escribe un programa que solicite al usuario el precio de un producto y
    // su categoría (A, B o C).
    // Luego, aplique los siguientes descuentos:
    // Categoría A: 10% de descuento
    // Categoría B: 15% de descuento
    // Categoría C: 20% de descuento
    // El programa debe mostrar el precio original, el descuento aplicado y el
    // precio final
    // Ejemplo de entrada/salida:
    // Ingrese el precio del producto: 1000
    // Ingrese la categoría del producto (A, B o C): B
    // Descuento aplicado: 15%
    // Precio final: 850.0

    // System.out.println("Bienvenido Sr. Cliente, por favor, ingrese su categoria:
    // ");
    // String categoria = input.nextLine();
    // System.out.println("Ingrese el precio de su producto: ");
    // int precio = input.nextInt();
    // double descuento = 100;
    // if (categoria.equalsIgnoreCase("a")) {
    // descuento = 10;
    // } else if (categoria.equalsIgnoreCase("b")) {
    // descuento = 15;
    // } else if (categoria.equalsIgnoreCase("c")) {
    // descuento = 20;
    // }
    // double precioFinal = precio - (precio * (descuento / 100));
    // System.out.println("El precio del producto es: " + precio + " el descuento es
    // de: " + descuento + "%.");
    // System.out.println("El precio final del producto es: " + precioFinal);

    // FIN ACTIVIDAD 4

    // 5. Suma de Números Pares (while).
    // Escribe un programa que solicite números al usuario y sume solo los
    // números pares. El ciclo debe continuar hasta que el usuario ingrese el número
    // 0, momento en el que se debe mostrar la suma total de los pares ingresados.
    // Ejemplo de entrada/salida:
    // Ingrese un número (0 para terminar): 4
    // Ingrese un número (0 para terminar): 7
    // Ingrese un número (0 para terminar): 2
    // Ingrese un número (0 para terminar): 0
    // La suma de los números pares es: 6

    // System.out.println("Ingrese un número (0 para terminar) ");
    // int numero = input.nextInt();
    // int sumaPares = 0;

    // do {
    // System.out.println("Ingrese un número (0 para terminar): ");
    // numero = input.nextInt();
    // if (numero % 2 == 0) {
    // sumaPares = sumaPares + numero;
    // }
    // } while (numero != 0);

    // System.out.println("la suma de los numero pares es de: " + sumaPares);
    // FIN ACTIVIDAD 5

    // 6. Contador de Positivos, Negativos y Ceros (for).
    // Escribe un programa que pida al usuario ingresar 10 números enteros y
    // cuente cuántos son positivos, negativos y cuántos son ceros.
    // Ejemplo de entrada/salida:
    // Ingrese el número 1: -5
    // Ingrese el número 2: 3
    // Ingrese el número 3: 0
    // Ingrese el número 4: -1
    // Ingrese el número 5: 6
    // Ingrese el número 6: 0
    // Ingrese el número 7: 9
    // Ingrese el número 8: -3
    // Ingrese el número 9: 4
    // Ingrese el número 10: -8
    // Resultados:
    // Positivos: 4
    // Negativos: 4
    // Ceros: 2

    // int contadorPositivo = 0;
    // int contadorNegativo = 0;
    // int contadorCeros = 0;
    // for (int i = 0; i < 5; i++) {
    // if (i == 0) {
    // System.out.println("Ingrese un numero entero: ");
    // } else {
    // System.out.println("Ingrese otro numero entero: ");
    // }
    // int numero = Integer.parseInt(input.nextLine());
    // if (numero > 0) {
    // contadorPositivo++;
    // } else if (numero < 0) {
    // contadorNegativo++;
    // } else {
    // contadorCeros++;
    // }
    // }
    // System.out.println("Positivos: " + contadorPositivo);
    // System.out.println("Negativos: " + contadorNegativo);
    // System.out.println("Ceros: " + contadorCeros);
    // FIN ACTIVIDAD 6

    // 7.Validación de Nota entre 0 y 10 (do-while).
    // Escribe un programa que solicite al usuario una nota entre 0 y 10. Si el
    // usuario ingresa un número fuera de este rango, debe seguir pidiéndole la nota
    // hasta que ingrese un valor válido.
    // Ejemplo de entrada/salida:
    // Ingrese una nota (0-10): 15
    // Error: Nota inválida. Ingrese una nota entre 0 y 10.
    // Ingrese una nota (0-10): -2
    // Error: Nota inválida. Ingrese una nota entre 0 y 10.
    // Ingrese una nota (0-10): 8
    // Nota guardada correctamente.

    // int nota;
    // do {
    // System.out.println("Ingrese una nota: (entre 0 y 10)");
    // nota = Integer.parseInt(input.nextLine());
    // } while (nota < 0 || nota > 10);
    // System.out.println("Nota guardada correctamente.");

    // FIN ACTIVIDAD 7

    // 8. Cálculo del Precio Final con impuesto y descuento.
    // Crea un método calcularPrecioFinal(double impuesto, double
    // descuento) que calcule el precio final de un producto en un e-commerce. La
    // fórmula es:
    // PrecioFinal = PrecioBase + (PrecioBase×Impuesto) − (PrecioBase×Descuento)
    // PrecioFinal = PrecioBase + (PrecioBase \times Impuesto) - (PrecioBase \times
    // Descuento)
    // Desde main(), solicita el precio base del producto, el porcentaje de
    // impuesto y el porcentaje de descuento, llama al método y muestra el precio
    // final.
    // Ejemplo de entrada/salida:
    // Ingrese el precio base del producto: 100
    // Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): 10
    // Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): 5
    // El precio final del producto es: 105.0

    // FUNCION calcularPrecioFinal()
    // double precio;
    // do {
    // System.out.println("Ingrese el precio de su producto: (debe ser mayor a 0)");
    // precio = Double.parseDouble(input.nextLine());
    // } while (precio < 0);

    // double descuento;
    // do {
    // System.out.println("Ingrese el descuento de su producto: (entre 0.0 y 1) ");
    // descuento = Double.parseDouble(input.nextLine());
    // } while (descuento < 0 || descuento > 1);
    // double impuesto;
    // do {
    // System.out.println("Ingrese el impuesto en porcentaje: (entre 0.0 y 1)");
    // impuesto = Double.parseDouble(input.nextLine());
    // } while (impuesto < 0 || impuesto > 1);

    // double precioFinal = calcularPrecioFinal(impuesto, descuento, precio);
    // System.out.println("El precio del producto es: " + precio);
    // System.out.println("El descuento del producto es: " + descuento);
    // System.out.println("El impuesto del producto es: " + impuesto);
    // System.out.println("El precio final producto es: " + precioFinal);

    // FIN ACTIVIDAD 8

    // 9. Composición de funciones para calcular costo de envío y total de compra.
    // a. calcularCostoEnvio(double peso, String zona): Calcula el costo de
    // envío basado en la zona de envío (Nacional o Internacional) y el peso del
    // paquete.
    // Nacional: $5 por kg
    // Internacional: $10 por kg
    // b. calcularTotalCompra(double precioProducto, double
    // costoEnvio): Usa calcularCostoEnvio para sumar el costo del producto con
    // el costo de envío.
    // Desde main(), solicita el peso del paquete, la zona de envío y el precio
    // del producto. Luego, muestra el total a pagar.
    // Ejemplo de entrada/salida:
    // Ingrese el precio del producto: 50
    // Ingrese el peso del paquete en kg: 2
    // Ingrese la zona de envío (Nacional/Internacional): Nacional
    // El costo de envío es: 10.0
    // El total a pagar es: 60.0
    // System.out.println("Ingrese el peso de su envio: ");
    // double peso = Double.parseDouble(input.nextLine());

    // System.out.println("Ingrese la zona de su envio: (Nacional o
    // Internacional)");
    // String zona = input.nextLine();

    // double costoEnvio = calcularCostoEnvio(peso, zona);

    // System.out.println("Ingrese el precio de su producto: ");
    // double precioProducto = Double.parseDouble(input.nextLine());

    // double precioFinal = calcularTotalcompra(precioProducto, costoEnvio);

    // System.out.println("La zona de envio es: " + zona);
    // System.out.println("El peso de su envio es: " + peso);
    // System.out.println("El precio del producto es: " + precioProducto);
    // System.out.println("El costo de envio es: " + costoEnvio);
    // System.out.println("El precio final del producto es: " + precioFinal);

    // FIN ACTIVIDAD 9

    // 10. Actualización de stock a partir de venta y recepción de productos.
    // Crea un método actualizarStock(int stockActual, int cantidadVendida,
    // int cantidadRecibida), que calcule el nuevo stock después de una venta y
    // recepción
    // de productos:
    // NuevoStock = StockActual − CantidadVendida + CantidadRecibida
    // NuevoStock = CantidadVendida + CantidadRecibida
    // Desde main(), solicita al usuario el stock actual, la cantidad vendida y la
    // cantidad recibida, y muestra el stock actualizado.
    // Ejemplo de entrada/salida:
    // Ingrese el stock actual del producto: 50
    // Ingrese la cantidad vendida: 20
    // Ingrese la cantidad recibida: 30
    // El nuevo stock del producto es: 60

    // System.out.println("Ingrese el stock actual: ");
    // int stockActual = Integer.parseInt(input.nextLine());
    // System.out.println("Ingrese la cantidad vendida: ");
    // int cantidadVendida = Integer.parseInt(input.nextLine());
    // System.out.println("Ingrese la cantidad recibida: ");
    // int cantidadRecibida = Integer.parseInt(input.nextLine());

    // stockActual = actualizarStock(stockActual, cantidadVendida,
    // cantidadRecibida);
    // System.out.println("El nuevo stock del producto es: " + stockActual);

    // 11. Cálculo de descuento especial usando variable global.
    // Declara una variable global Ejemplo de entrada/salida: = 0.10. Luego, crea
    // un
    // método calcularDescuentoEspecial(double precio) que use la variable global
    // para
    // calcular el descuento especial del 10%.
    // Dentro del método, declara una variable local descuentoAplicado, almacena
    // el valor del descuento y muestra el precio final con descuento.
    // Ejemplo de entrada/salida:
    // Ingrese el precio del producto: 200
    // El descuento especial aplicado es: 20.0

    // System.out.println("Ingrese el precio de su producto: ");
    // double precio = Double.parseDouble(input.nextLine());
    // double PrecioConDescuento = calcularDescuentoEspecial(precio);
    // System.out.println("El precio del producto es: " + precio);
    // System.out.println("El descuento especial es: " + (descuentoEspecial * 100));
    // System.out.println("El precio final con descuento es: " +
    // PrecioConDescuento);

    // FIN ACTIVIDAD 11 //

    // 12. Modificación de un array de precios y visualización de resultados.
    // Crea un programa que:
    // a. Declare e inicialice un array con los precios de algunos productos.
    // b. Muestre los valores originales de los precios.
    // c. Modifique el precio de un producto específico.
    // d. Muestre los valores modificados.
    // Salida esperada:
    // Precios originales:
    // Precio: $199.99
    // Precio: $299.5
    // Precio: $149.75
    // Precio: $399.0
    // Precio: $89.99
    // Precios modificados:
    // Precio: $199.99
    // Precio: $299.5
    // Precio: $129.99
    // Precio: $399.0
    // Precio: $89.99
    // Conceptos Clave Aplicados:
    // ✔ Uso de arrays (double[]) para almacenar valores.
    // ✔ Recorrido del array con for-each para mostrar valores.
    // ✔ Modificación de un valor en un array mediante un índice.
    // ✔ Reimpresión del array después de la modificación.

    // double[] arrPreciosProductos = { 1, 2, 3, 4, 5 };
    // System.out.println("Precios: ");
    // for (int i = 0; i < arrPreciosProductos.length; i++) {
    // System.out.println("Indice" + i + ": " + arrPreciosProductos[i]);
    // }
    // System.out.println("A continuacion modificaremos 2 elementos del array
    // precios: ");
    // arrPreciosProductos[2] = 20;
    // arrPreciosProductos[3] = 570;
    // System.out.println("Indice 2 y 3 del array precio han sido modificados: ");
    // for (int i = 0; i < arrPreciosProductos.length; i++) {
    // System.out.println("Indice" + i + ": " + arrPreciosProductos[i]);
    // }
    // FIN ACTIVIDAD 12 //

    // 13. Impresión recursiva de arrays antes y después de modificar un elemento.
    // Crea un programa que:
    // a. Declare e inicialice un array con los precios de algunos productos.
    // b. Use una función recursiva para mostrar los precios originales.
    // c. Modifique el precio de un producto específico.
    // d. Use otra función recursiva para mostrar los valores modificados.
    // Salida esperada:
    // Precios originales:
    // Precio: $199.99
    // Precio: $299.5
    // Precio: $149.75
    // Precio: $399.0
    // Precio: $89.99
    // Precios modificados:
    // Precio: $199.99
    // Precio: $299.5
    // Precio: $129.99
    // Precio: $399.0
    // Precio: $89.99
    int indice = 0;
    double[] arrPrecios = { 29.9, 30.6, 107.99 };
    System.out.println("Array de precios: ");
    // Mostramos el array //
    mostrarElementoArray(arrPrecios, indice);
    // Modificamos el array //
    System.out.println("A continuacion modificaremos los elementos del array: \n");
    double[] arrayPreciosModificados = modificarArrayDouble(arrPrecios);
    // Mostramos el array modificado //
    System.out.println("Array de precios modificados: ");
    mostrarElementoArray(arrayPreciosModificados, indice);

    // FIN ACTIVIDAD 13 //
    input.close();

    }
    
  // PARTE DE LA ACTIVIDAD 8 //
  // Metodo calcularPreciofinal() //
  public static double calcularPrecioFinal(double impuesto, double descuento, double precio) {
    double precioFinal = (precio - (precio * descuento)) + (precio * impuesto);
    return precioFinal;
  }

  // PARTE DE LA ACTIVIDAD 9 //
  // Metodo calcularCostoEnvio() //
  public static double calcularCostoEnvio(double peso, String zona) {
    int costoKilo = 1;
    if (zona.equalsIgnoreCase("Nacional")) {
      costoKilo = 5;
    } else if (zona.equalsIgnoreCase("Internacional")) {
      costoKilo = 10;
    }
    double costoEnvio = costoKilo * peso;
    return costoEnvio;
  }

  // Metodo calcularTotalCompra() //
  public static double calcularTotalcompra(double precioProducto, double costoEnvio) {
    double costoTotal = costoEnvio + precioProducto;
    return costoTotal;
  }

  // PARTE DE LA ACTIVIDAD 10 //
  // Metodo actualizarStock(int stockActual, int cantidadVendida,
  // int cantidadRecibida) //
  public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
    if (cantidadVendida > 0 && cantidadRecibida > 0) {
      stockActual = (stockActual - cantidadVendida) + cantidadRecibida;
    } else if (cantidadRecibida > 0) {
      stockActual = stockActual + cantidadRecibida;
    } else if (cantidadVendida > 0) {
      stockActual = stockActual - cantidadVendida;
    }
    return stockActual;
  }

  // variable global para el ejercicio 11 //
  static double descuentoEspecial = 0.10;

  // PARTE DEL EJERCICIO 11 //
  // Metodo calcularDescuentoEspecial(double, precio) //

  public static double calcularDescuentoEspecial(double precio) {
    double descuentoAplicado = precio * descuentoEspecial;
    double precioFinal = precio - descuentoAplicado;

    return precioFinal;
  }

  // PARTE EJERCICIO 13 //
  public static void mostrarElementoArray(double[] arrPrecios, int indice) {
    if (indice >= arrPrecios.length) {
      return;
    } else {
      System.out.println(arrPrecios[indice]);
      mostrarElementoArray(arrPrecios, indice + 1);
    }
  }

  public static double[] modificarArrayDouble(double[] arrayOriginal) {
    Scanner input = new Scanner(System.in);
    for (int i = 0; i < arrayOriginal.length; i++) {
      System.out.println("Ingrese un numero para modifcar el elemento: " + (i + 1) + " del array.");
      double numero = Double.parseDouble(input.nextLine());
      arrayOriginal[i] = numero;
    }
    input.close();
    return arrayOriginal;

  }
  
}
