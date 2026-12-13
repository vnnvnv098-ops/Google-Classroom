
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.MaterialEntity;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class MaterialRepositoryImpl implements MaterialRepository {

    private final SessionFactory factory;

    @Override
    public Integer saveMaterial(MaterialEntity material) {
        Session session = factory.getCurrentSession();
        session.save(material);
        return 1;
    }

    @Override
    public MaterialEntity getByMaterialId(String materialId) {

        Session session = factory.getCurrentSession();

        return session.get(MaterialEntity.class, materialId);
    }

    @Override
    public List<MaterialEntity> getAllMaterials() {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "FROM MaterialEntity m ORDER BY m.createdAt DESC",
                MaterialEntity.class
        ).getResultList();
    }

    @Override
    public List<MaterialEntity> getByClassroomId(String classroomId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "FROM MaterialEntity m " +
                "WHERE m.classroom.classroomId = :classroomId " +
                "ORDER BY m.createdAt DESC",
                MaterialEntity.class
        )
        .setParameter("classroomId", classroomId)
        .getResultList();
    }

    @Override
    public List<MaterialEntity> getByTopicId(String topicId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "FROM MaterialEntity m " +
                "WHERE m.topic.topicId = :topicId " +
                "ORDER BY m.createdAt DESC",
                MaterialEntity.class
        )
        .setParameter("topicId", topicId)
        .getResultList();
    }

    @Override
    public Integer updateMaterial(MaterialEntity material) {

        Session session = factory.getCurrentSession();

        session.merge(material);

        return 1;
    }

    @Override
    public Integer deleteMaterial(String materialId) {

        Session session = factory.getCurrentSession();

        MaterialEntity material =
                session.get(MaterialEntity.class, materialId);

        if (material == null) {
            return 0;
        }

        session.delete(material);

        return 1;
    }
}
