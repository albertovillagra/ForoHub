import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @PostMapping
    public DatosRespuestaTopico crearTopico(@RequestBody DatosRegistroTopico datos){

        if(repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())){
            throw new RuntimeException("Topico duplicado");
        }

        Topico topico = new Topico(datos);

        repository.save(topico);

        return new DatosRespuestaTopico(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getAutor(),
                topico.getCurso()
        );
    }

    @GetMapping
    public List<Topico> listarTopicos(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico obtenerTopico(@PathVariable Long id){
        return repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Topico actualizar(@PathVariable Long id, @RequestBody DatosRegistroTopico datos){

        Topico topico = repository.findById(id).orElseThrow();

        topico = new Topico(datos);

        return repository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        repository.deleteById(id);
    }
}