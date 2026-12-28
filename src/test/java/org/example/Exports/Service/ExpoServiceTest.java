package org.example.Exports.Service;

import org.example.Exports.CustomException;
import org.example.Exports.DTO.CreateExpoDTO;
import org.example.Exports.DTO.ExpoDTO;
import org.example.Exports.DTO.UpdateExpoDTO;
import org.example.Exports.Entity.ExpoEntity;
import org.example.Exports.Repository.ExpoRepository;
import org.hibernate.sql.Update;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class ExpoServiceTest {

    @Mock
    ExpoRepository expoRepository;
    @InjectMocks
    ExpoService expoService;

        @Test
        public void insertRecord() {
            CreateExpoDTO entity=new CreateExpoDTO();
            entity.setClientExpoId(1);
            entity.setLastName("lastname");
            entity.setFirstName("firstname");
            entity.setExpoProduct("product");
            entity.setExpoQuantity(11);
            entity.setExpoCountry("country");
            String result=expoService.insertRecord(entity);
            assertEquals("Successfully Record got inserted",result);
            ExpoEntity  entity1=new ExpoEntity();
            verify(expoRepository).save(entity1);
        }

    @Test
    public void getRecordById() {
        ExpoEntity entity=new ExpoEntity();
        entity.setClientExpoId(1);
        entity.setLastName("lastname");
        entity.setFirstName("firstname");
        entity.setExpoProduct("product");
        entity.setExpoQuantity(11);
        entity.setExpoCountry("country");
        when(expoRepository.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        ExpoEntity result=expoService.getRecordById(1);
        verify(expoRepository).findById(1);
        assertNotNull(result);
        assertEquals("lastname",result.getLastName());
        assertEquals("firstname",result.getFirstName());

        assertEquals("product",result.getExpoProduct());

        assertEquals(11,result.getExpoQuantity());

        assertEquals("country",result.getExpoCountry());

        assertEquals(1,result.getClientExpoId());

    }
    @Test
    public void getRecordByIdIfthereisnorecordindb() throws CustomException {
        Integer id=2;
//        assertThrows(CustomException.class,()->expoService.getRecordById(id));
        when(expoRepository.findById(id)).thenReturn(Optional.empty());
        CustomException customException= Assertions.assertThrows(CustomException.class,()->expoService.getRecordById(2));
        verify(expoRepository).findById(id);
    }

    private void assertThrows(Class<CustomException> customExceptionClass) {
    }


    @Test
    public void getAllRecords() {
        
    }

    @Test
    public void updateClientById() {
            ExpoEntity entity1=new ExpoEntity();
        UpdateExpoDTO entity=new UpdateExpoDTO();
        entity.setClientExpoId(1);
        entity.setLastName("lastname");
        entity.setFirstName("firstname");
        entity.setExpoProduct("product");
        entity.setExpoQuantity(11);
        entity.setExpoCountry("country");
        when(expoRepository.findById(Mockito.anyInt())).thenReturn(Optional.of(entity1));
        when(expoRepository.save(entity1)).thenReturn(entity1);
        ExpoEntity result=expoService.updateClientById(entity);
        assertNotNull(result);
    }
    @Test
    public void updateClientByIdWithNullValidation() {
            ExpoEntity entity1=new ExpoEntity();
        UpdateExpoDTO entity=new UpdateExpoDTO();
        entity.setClientExpoId(1);
        entity.setLastName("lastname");
        entity.setFirstName("firstname");
        entity.setExpoProduct("product");
        when(expoRepository.findById(Mockito.anyInt())).thenReturn(Optional.of(entity1));
        when(expoRepository.save(entity1)).thenReturn(entity1);
        ExpoEntity result=expoService.updateClientById(entity);
        assertNotNull(result);
    }

    @Test
    public void modifyClient() {
        ExpoEntity entity=new ExpoEntity();
        entity.setClientExpoId(1);
        entity.setLastName("lastname");
        entity.setFirstName("firstname");
        entity.setExpoProduct("product");
        entity.setExpoQuantity(11);
        entity.setExpoCountry("country");
        ExpoDTO dto=new ExpoDTO();
        dto.setClientExpoId(1);
        dto.setLastName("lastname");
        dto.setFirstName("firstname");
        dto.setExpoProduct("product");
        dto.setExpoQuantity(11);
        dto.setExpoCountry("country");

        when(expoRepository.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        when(expoRepository.save(Mockito.any())).thenReturn(entity);
        ExpoEntity result=expoService.modifyClient(dto);
        assertNotNull(result);
    }
    @Test
    public void modifyClientWithNullValidations() {
        ExpoEntity entity=new ExpoEntity();
        entity.setClientExpoId(1);
        entity.setLastName("lastname");
        entity.setFirstName("firstname");
        entity.setExpoProduct("product");
        entity.setExpoQuantity(11);
        entity.setExpoCountry("country");
        ExpoDTO dto=new ExpoDTO();
        dto.setClientExpoId(1);

        when(expoRepository.findById(Mockito.anyInt())).thenReturn(Optional.of(entity));
        when(expoRepository.save(Mockito.any())).thenReturn(entity);
        ExpoEntity result=expoService.modifyClient(dto);
        assertNotNull(result);
    }
}