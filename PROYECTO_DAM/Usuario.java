
/**
 * Write a description of class Usuario here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Usuario
{
    private int id;
    private String nombre;
    private String alias;
    private String foto;
    private String ubicacion;
    private int puntos;
    /**
     * Constructor for objects of class Usuario
     */
    public Usuario()
    {
        this.id = 0;
        this.nombre = "";
        this.alias = "";
        this.foto = "";
        this.ubicacion = "";
        this.puntos = 0;
        
    }

    public void publicar(){
        Anuncio anuncios = new Anuncio();
        anuncios.publicar();
        
        Publicacion publicacion = new Publicacion();
        publicacion.publicar();
    }
    
    public void darMeGusta(){
        Publicacion publicacion = new Publicacion();
        publicacion.darMeGusta();
    }
    
    public void guardarPublicacion(){
        Publicacion publicacion = new Publicacion();
        publicacion.guardarPublicacion();
    }
    
    public void comentar(){
        Publicacion publicacion = new Publicacion();
        publicacion.comentar();
    }
    
    public void seguir(){
        Usuario usuario2 = new Usuario();
        usuario2.seguir();
    }
    
    public void jugarReto(){
        Reto reto1 = new Reto();
        reto1.jugar();
    }
    
    public void canjearPuntos(){
        Premio premio1 = new Premio();
    }
    
    public void recibeNotificaciones(){
        Notificacion notificacion = new Notificacion();
    }
    
    public void participaEnUnSorteo(){
        Sorteo sorteo1 = new Sorteo();
        sorteo1.participar();
    }
}

