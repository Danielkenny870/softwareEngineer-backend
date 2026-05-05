package com.cozatech.softwareengineers;

import jakarta.persistence.Id;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping ("/api/v1/software-engineer")
public class SoftwareEngineerController {

    //now create an instance of the Entity class stored in a list
    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    //endpoint to get all engineer
    @GetMapping
    public List<SoftwareEngineerDTO> getAllSoftwareEngineer(){
        return softwareEngineerService.getAllSoftwareEngineer();

    }

    //endpoint to add engineer
    @PostMapping
    //here in the controller part, create a method to also add the softwareEngineer
    public SoftwareEngineerDTO createSoftwareEngineer(@RequestBody SoftwareEngineerDTO dto){

        //return the created object
        return softwareEngineerService.createNewEngineer(dto);


    }


    //the method to get the engineers by ID from service layer
    //@GetMapping("{id}")//
    //public SoftwareEngineerDTO getSoftwareEngineerById(@PathVariable Integer id){
   // }//

    //the method to delete engineers by Id
    @DeleteMapping("{id}")
    public void deleteSoftwareById(@PathVariable Integer id){
        softwareEngineerService.deleteSoftwareEngineerById(id);
    }

    //implement and call the method
    @PutMapping("{id}")
    public SoftwareEngineerDTO updateSoftwareEngineer(@PathVariable Integer id,
                                                         @RequestBody SoftwareEngineerDTO dto){

        return softwareEngineerService.updateSoftwareEngineer(id, dto);

    }


}
