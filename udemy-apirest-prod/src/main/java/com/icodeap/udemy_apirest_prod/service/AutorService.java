package com.icodeap.udemy_apirest_prod.service;

import com.icodeap.udemy_apirest_prod.entity.Autor;
import com.icodeap.udemy_apirest_prod.entity.dtos.AutorDTO;
import com.icodeap.udemy_apirest_prod.repository.AutorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class AutorService {
    private AutorRepository autorRepository;
    private final ModelMapper modelMapper;

    public AutorService(ModelMapper modelMapper, AutorRepository autorRepository) {
        this.modelMapper = modelMapper;
        this.autorRepository = autorRepository;
    }

    public AutorDTO save(AutorDTO autorDTO){
        //De DTO a Autor
        Autor autor = modelMapper.map(autorDTO,Autor.class);
        return modelMapper.map(autorRepository.save(autor), AutorDTO.class) ;
    }

    public List<AutorDTO> findAll(){
        return autorRepository.findAll().stream().map(
                autor->{
                    return modelMapper.map(autor,AutorDTO.class);
                }
        ).collect(Collectors.toList());
    }

    public Optional<AutorDTO> findById(Long id)
    {
        return autorRepository.findById(id).map(
                autorDB->{
                    return modelMapper.map(autorDB, AutorDTO.class);
                }
        );
    }

    public boolean deleteById(Long id)
    {
        return autorRepository.findById(id).map(
                autor->{
                    autorRepository.delete(autor);
                    return true;
                }
        ).orElse(false);

    }

    public Optional<AutorDTO> update(AutorDTO autorDTO){

        Autor autor = modelMapper.map(autorDTO, Autor.class);

        return autorRepository.findById(autor.getId()).map(
                autorBD->{
                    autorBD.setNombre(autor.getNombre());
                    autorBD.setApellido(autor.getApellido());
                    autorBD.setTelefono(autor.getTelefono());
                    return modelMapper.map(autorRepository.save(autorBD), AutorDTO.class);
                }
        );
    }
}
