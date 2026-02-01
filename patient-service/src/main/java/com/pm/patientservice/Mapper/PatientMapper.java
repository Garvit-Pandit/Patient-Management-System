package com.pm.patientservice.Mapper;

import com.pm.patientservice.DTO.PatientRequestDTO;
import com.pm.patientservice.DTO.PatientResponseDTO;
import com.pm.patientservice.Model.Patient;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;

import java.time.LocalDate;

public class PatientMapper {

    //    Create a single instance of ModelMapper to reuse (Better performance)
    private static final ModelMapper modelMapper = new ModelMapper();

    /*  make strategy strict so that it won't be converted partially
        FieldMatchingEnabled reduce the overhead of converting same type again
        SkipNullEnabled to prevent from Entity data is empty and mapper will try to covert null into destination type
     */
    static {
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setFieldMatchingEnabled(true)
                .setSkipNullEnabled(true);

        modelMapper.addConverter(context ->
                        context.getSource() == null ? null : LocalDate.parse(context.getSource()),
                String.class, LocalDate.class);

        // OPTIONAL: Add this if you want ResponseDTO (String) to show Entity (LocalDate) correctly
        modelMapper.addConverter(context ->
                        context.getSource() == null ? null : context.getSource().toString(),
                LocalDate.class, String.class);
    }

    //    copy dto blueprint and put patient data inside it, use modelMapper updated configuration for conversion rules
    public static PatientResponseDTO modelToDTO(Patient patient) {
        return modelMapper.map(patient, PatientResponseDTO.class);
    }

    public static Patient DtoToModel(PatientRequestDTO patientRequestDTO) {
        return modelMapper.map(patientRequestDTO, Patient.class);
    }
}
