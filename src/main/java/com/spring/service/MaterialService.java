
package com.spring.service;

import java.util.List;

import com.spring.dto.MaterialDTO;

public interface MaterialService {

    Integer createMaterial(MaterialDTO materialDTO, String userId);

    MaterialDTO getByMaterialId(String materialId);

    List<MaterialDTO> getAllMaterials();

    List<MaterialDTO> getByClassroomId(String classroomId);

    List<MaterialDTO> getByTopicId(String topicId);

    Integer updateMaterial(MaterialDTO materialDTO, String userId);

    Integer deleteMaterial(String materialId, String userId);
}
