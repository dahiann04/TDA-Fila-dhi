import java.util.LinkedList;
import java.util.Queue;

public class Fila {
    public static void main(String[] args) throws Exception {
        Queue<String> impresora = new LinkedList<>();

        impresora.add("ReporteFinal.xlsx");
        impresora.add("Resumen.docx");
        impresora.add("Instrucciones.docx");

        System.out.println("Documentos que esta en espera: "+impresora);

    String archivoSiguiente = impresora.poll();
    System.out.println("Se imprimio el archivo: "+archivoSiguiente);

    System.out.println("Documentos que esta en espera: "+impresora);

    impresora.add("ProyectoJava.zip");
    System.out.println("Se agrego un documento a la fila: "+impresora);

    System.out.println("Documentos que esta en espera: "+impresora);
        archivoSiguiente = impresora.poll();
        System.out.println("Se imprimio el archivo: "+archivoSiguiente);
        System.out.println("Documentos en espera: "+impresora);
    }
}