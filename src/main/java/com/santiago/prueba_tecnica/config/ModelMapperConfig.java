package com.santiago.prueba_tecnica.config;

import com.santiago.prueba_tecnica.dtos.TareaResponseDto;
import com.santiago.prueba_tecnica.schemas.Tarea;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.typeMap(Tarea.class, TareaResponseDto.class)
                .addMapping(src -> src.getUsuario().getUser_name(), TareaResponseDto::setUser_name);
        return modelMapper;
    }
}
