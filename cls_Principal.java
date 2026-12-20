public class cls_Principal {
public static void(String[]args) {
cls_Tarea t1 = new cls_Tarea("Estudiar POO", "Pendiente");
cls_Tarea t2 = new cls_Tarea("Hacer informe de Git","En proceso");
System.out.println(t1.getTitulo() + "-" + t1.getEstado());
System.out.println(t2.getTitulo() + "-" + t2.getEstado());
}
}
