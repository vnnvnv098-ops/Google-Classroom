
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.MaterialAttachmentEntity;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class MaterialAttachmentRepositoryImpl
        implements MaterialAttachmentRepository {

    private final SessionFactory factory;

    @Override
    public Integer saveAttachment(MaterialAttachmentEntity attachment) {

        Session session = factory.getCurrentSession();

        session.save(attachment);

        return 1;
    }

    @Override
    public MaterialAttachmentEntity getByAttachmentId(String attachmentId) {

        Session session = factory.getCurrentSession();

        return session.get(MaterialAttachmentEntity.class, attachmentId);
    }

    @Override
    public List<MaterialAttachmentEntity> getByMaterialId(String materialId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "FROM MaterialAttachmentEntity a " +
                "WHERE a.material.materialId = :materialId " +
                "ORDER BY a.createdAt ASC",
                MaterialAttachmentEntity.class
        )
        .setParameter("materialId", materialId)
        .getResultList();
    }

    @Override
    public Integer deleteAttachment(String attachmentId) {

        Session session = factory.getCurrentSession();

        MaterialAttachmentEntity attachment =
                session.get(MaterialAttachmentEntity.class, attachmentId);

        if (attachment == null) {
            return 0;
        }

        session.delete(attachment);

        return 1;
    }

    @Override
    public Integer deleteByMaterialId(String materialId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "DELETE FROM MaterialAttachmentEntity a " +
                "WHERE a.material.materialId = :materialId"
        )
        .setParameter("materialId", materialId)
        .executeUpdate();
    }
}
