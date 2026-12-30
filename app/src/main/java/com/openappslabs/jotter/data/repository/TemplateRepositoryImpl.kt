/*
 * Copyright (c) 2026 Open Apps Labs
 *
 * This file is part of Jotter
 *
 * Jotter is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *
 * Jotter is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY;
 * without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 */
package com.openappslabs.jotter.data.repository

import com.openappslabs.jotter.data.model.Template
import com.openappslabs.jotter.data.source.TemplateDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TemplateRepositoryImpl @Inject constructor(
    private val templateDao: TemplateDao
) : TemplateRepository {

    override fun getAllTemplates(): Flow<List<Template>> {
        return templateDao.getAllTemplates()
    }

    override suspend fun getTemplateById(templateId: Int): Template? {
        return templateDao.getTemplateById(templateId)
    }

    override suspend fun addTemplate(template: Template): Long {
        return templateDao.insert(template)
    }

    override suspend fun updateTemplate(template: Template) {
        templateDao.update(template)
    }

    override suspend fun deleteTemplate(templateId: Int) {
        templateDao.deleteTemplateById(templateId)
    }
}
