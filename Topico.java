import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensaje;
    private String autor;
    private String curso;

    private LocalDateTime fechaCreacion = LocalDateTime.now();

    public Topico(){}

    public Topico(DatosRegistroTopico datos){

        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = datos.autor();
        this.curso = datos.curso();
    }

    public Long getId(){ return id; }
    public String getTitulo(){ return titulo; }
    public String getMensaje(){ return mensaje; }
    public String getAutor(){ return autor; }
    public String getCurso(){ return curso; }
}