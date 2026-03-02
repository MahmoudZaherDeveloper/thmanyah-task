package com.zaher.thmanyahtask.domain.usecase

import com.zaher.thmanyahtask.domain.repository.HomeRepository
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class GetHomeSectionsUseCaseTest {

    @Test
    fun `invoke calls getHomeSections on repository`() {
        val repository = mockk<HomeRepository>(relaxed = true)
        val useCase = GetHomeSectionsUseCase(repository)

        useCase()

        verify { repository.getHomeSections() }
    }
}
