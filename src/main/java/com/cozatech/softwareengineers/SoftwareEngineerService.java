package com.cozatech.softwareengineers;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SoftwareEngineerService {

    //create an instance of the repository class and implement the constructor
    private final SoftwareEngineerRepository softwareEngineerRepository;

      public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    //convert Entity to DTO
    private SoftwareEngineerDTO convertToDTO(SoftwareEngineerEntity softwareEngineerEntity) {
          SoftwareEngineerDTO dto = new SoftwareEngineerDTO();
          dto.setName(softwareEngineerEntity.getName());
          dto.setTechStack(softwareEngineerEntity.getTechStack());
          return dto;

    }

    //convert DTO to Entity
    private SoftwareEngineerEntity convertToEntity(SoftwareEngineerDTO dto){
          SoftwareEngineerEntity entity = new SoftwareEngineerEntity();
          entity.setName(dto.getName());
          entity.setTechStack(dto.getTechStack());
          return entity;


    }

    //create a method to get all the engineers from the database
    public List<SoftwareEngineerDTO> getAllSoftwareEngineer(){
        return softwareEngineerRepository.findAll() //get list of entity
                .stream() //turn entity to Stream
                .map(this::convertToDTO) //convert each entity to DTO
                .collect(Collectors.toList()); //this convert the DTO back to list

    }


    //create a method to add new engineers from the endpoint, adding Engineer and save them to the database

    public SoftwareEngineerDTO createNewEngineer(SoftwareEngineerDTO dto){
        //convert the incoming dto to entity because repository only understand entity
          SoftwareEngineerEntity entity =  convertToEntity(dto);

          //save the converted entity to database
        SoftwareEngineerEntity savedEntity = softwareEngineerRepository.save(entity);

        //convert back to DTO and return
        return convertToDTO(savedEntity);
    }

    //create a request to get software-engineer by ID else throw error


    //create a request to delete softwareEngineer by ID else throw error
    public void deleteSoftwareEngineerById(Integer id){
        softwareEngineerRepository.deleteById(id);
    }

    //let's write a PUT method to update existing from the database and get it saved....following the modern approach
    public SoftwareEngineerDTO updateSoftwareEngineer(Integer id, SoftwareEngineerDTO dto){

          //look for existing engineer by id
        SoftwareEngineerEntity existing = softwareEngineerRepository.findById(id).orElseThrow(() -> new RuntimeException("No Engineer found"));

        //update the required engineer
        existing.setName(dto.getName());
        existing.setTechStack(dto.getTechStack());

        //save the updated engineers
        SoftwareEngineerEntity updated = softwareEngineerRepository.save(existing);

        //convert back to DTO and return updated result
        return convertToDTO(updated);


    }

}
