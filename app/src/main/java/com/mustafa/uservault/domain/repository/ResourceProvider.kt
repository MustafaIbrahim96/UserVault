package com.mustafa.uservault.domain.repository

interface ResourceProvider {
    fun getString(resId: Int): String
}