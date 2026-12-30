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
import kotlinx.coroutines.flow.Flow

interface TemplateRepository {

    /** All user-created templates. */
    fun getAllTemplates(): Flow<List<Template>>

    suspend fun getTemplateById(templateId: Int): Template?

    suspend fun addTemplate(template: Template): Long

    suspend fun updateTemplate(template: Template)

    suspend fun deleteTemplate(templateId: Int)
}
