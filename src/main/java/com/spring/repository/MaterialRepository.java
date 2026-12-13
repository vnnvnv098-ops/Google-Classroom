
package com.spring.repository;

import java.util.List;

import com.spring.entity.MaterialEntity;

public interface MaterialRepository {

    Integer saveMaterial(MaterialEntity material);

    MaterialEntity getByMaterialId(String materialId);

    List<MaterialEntity> getAllMaterials();

    List<MaterialEntity> getByClassroomId(String classroomId);

    List<MaterialEntity> getByTopicId(String topicId);

    Integer updateMaterial(MaterialEntity material);

    Integer deleteMaterial(String materialId);
}
