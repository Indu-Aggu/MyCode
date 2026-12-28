package org.example.Exports.Service;

import org.example.Exports.CustomException;
import org.example.Exports.DTO.CreateExpoDTO;
import org.example.Exports.DTO.ExpoDTO;
import org.example.Exports.DTO.UpdateExpoDTO;
import org.example.Exports.Entity.ExpoEntity;
import org.example.Exports.Repository.ExpoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;

@Service
public class ExpoService {

    private final ExpoRepository expoRepository;

    public ExpoService(ExpoRepository expoRepository) {
        this.expoRepository = expoRepository;
    }

    public String insertRecord(CreateExpoDTO expoDTO){
        ExpoEntity expoEntity=new ExpoEntity();
        expoEntity.setExpoCountry(expoDTO.getExpoCountry());
        expoEntity.setExpoProduct(expoDTO.getExpoProduct());
        expoEntity.setExpoQuantity(expoDTO.getExpoQuantity());
        expoEntity.setLastName(expoDTO.getLastName());
        if(Objects.nonNull(expoDTO.getFirstName())) {
            expoEntity.setFirstName(expoDTO.getFirstName());
        }
        expoRepository.save(expoEntity);
        return "Successfully Record got inserted";
    }
    public ExpoEntity getRecordById(Integer clientExpoId) {
            return expoRepository.findById(clientExpoId).orElseThrow(
                    ()->new CustomException("Record does not exist with the given id:"+clientExpoId)
            );
    }
    public List<ExpoEntity> getAllRecords(){
        return expoRepository.findAll();
    }

    public ExpoEntity updateClientById(UpdateExpoDTO expoEntity) {
        ExpoEntity entity = getRecordById(expoEntity.getClientExpoId());

        if (expoEntity.getExpoQuantity() != null) {
                entity.setExpoQuantity(expoEntity.getExpoQuantity());
        }
        if (expoEntity.getExpoCountry() != null) {
            entity.setExpoCountry(expoEntity.getExpoCountry());
        }

        return expoRepository.save(entity);
    }
    public ExpoEntity modifyClient(ExpoDTO expoDTO){
        ExpoEntity entity = getRecordById(expoDTO.getClientExpoId());

        if (expoDTO.getExpoQuantity() != null) {
            entity.setExpoQuantity(expoDTO.getExpoQuantity());
        }
        if (expoDTO.getExpoCountry() != null) {
            entity.setExpoCountry(expoDTO.getExpoCountry());
        }if (expoDTO.getExpoProduct() != null) {
            entity.setExpoProduct(expoDTO.getExpoProduct());
        }
        if (expoDTO.getLastName() != null) {
            entity.setLastName(expoDTO.getLastName());
        }
        if (expoDTO.getFirstName() != null) {
            entity.setFirstName(expoDTO.getFirstName());
        }

        return expoRepository.save(entity);
    }
}
