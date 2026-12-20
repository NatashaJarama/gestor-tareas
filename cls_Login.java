public class cls_Login {
private String ususario;
private String clave;

public cls_Login(String ususario, String clave) {
this.usuario = usuario;
this.clave = clave;
}
public boolean validar() {
return usuario.equals("admin") && clave.equals("1234");
}
}

