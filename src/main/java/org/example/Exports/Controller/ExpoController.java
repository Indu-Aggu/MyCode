package org.example.Exports.Controller;

import lombok.extern.slf4j.Slf4j;
import org.example.Exports.DTO.CreateExpoDTO;
import org.example.Exports.DTO.ExpoDTO;
import org.example.Exports.DTO.UpdateExpoDTO;
import org.example.Exports.Entity.ExpoEntity;
import org.example.Exports.Service.ExpoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/expo")
public class ExpoController {
private final ExpoService expoService;

    public ExpoController(ExpoService expoService) {
        this.expoService = expoService;
    }

    @PostMapping("/saveRecords")
    public void saveRecord(@RequestBody CreateExpoDTO entity){
        String output=expoService.insertRecord(entity);
        System.out.println(output);
    }

    @GetMapping("/{id}")
    public ExpoEntity getRecordsById(@PathVariable Integer id){

        return expoService.getRecordById(id);
    }

    @GetMapping("/findAll")
    public List<ExpoEntity> getAllRecords(){
        return expoService.getAllRecords();
    }

    @PutMapping("/updateById")
    public ExpoEntity updateClientById(@RequestBody UpdateExpoDTO expoEntity){
        return expoService.updateClientById(expoEntity);
    }
    @PatchMapping("/modifyClient")
    public ExpoEntity modifyClient(@RequestBody ExpoDTO expoDTO){
        return expoService.modifyClient(expoDTO);
    }
}
