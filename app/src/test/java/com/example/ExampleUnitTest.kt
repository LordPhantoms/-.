package com.example

import com.example.data.seed.AtlasSeedData
import com.example.data.seed.FactsSeedPart1
import com.example.data.seed.FactsSeedPart2
import com.example.data.seed.FactsSeedPart3
import com.example.data.seed.InfographicSeedData
import com.example.data.seed.InteractiveSeedData
import com.example.data.seed.SpaceSeedData
import com.example.model.InfographicType
import com.example.util.PersianTextNormalizer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `persian text normalizer unifies arabic characters and zwnj`() {
        val raw = "  تخت\u200Cجمشید و كوروش كبير  "
        val normalized = PersianTextNormalizer.normalize(raw)
        assertEquals("تخت جمشید و کوروش کبیر", normalized)
    }

    @Test
    fun `seed dataset has unique ids and valid related links`() {
        val allFacts = FactsSeedPart1.getFacts() + FactsSeedPart2.getFacts() + FactsSeedPart3.getFacts()
        val ids = allFacts.map { it.id }
        assertEquals("Duplicate fact IDs found", ids.size, ids.toSet().size)

        val idSet = ids.toSet()
        allFacts.forEach { fact ->
            if (fact.relatedFactIds.isNotBlank()) {
                fact.relatedFactIds.split(",").forEach { relId ->
                    assertTrue("Invalid related fact ID $relId in ${fact.id}", relId in idSet)
                }
            }
        }

        val quiz = InteractiveSeedData.getQuizQuestions()
        assertEquals(quiz.size, quiz.map { it.id }.toSet().size)

        val tm = InteractiveSeedData.getTruthOrMythItems()
        assertEquals(tm.size, tm.map { it.id }.toSet().size)
    }

    @Test
    fun `v2 atlas, space, and infographics datasets are complete and cross-linked`() {
        val allFactIds = (FactsSeedPart1.getFacts() + FactsSeedPart2.getFacts() + FactsSeedPart3.getFacts())
            .map { it.id }
            .toSet()

        // Atlas checks
        assertTrue(AtlasSeedData.countries.size >= 14)
        val iran = AtlasSeedData.findById("iran")
        assertNotNull(iran)
        assertTrue(iran!!.isIranHighlight)
        assertTrue(iran.civilizations.size >= 4)
        assertTrue(iran.landmarks.size >= 5)
        assertTrue(iran.historicalCities.size >= 4)
        assertTrue(iran.historicalFigures.size >= 4)
        AtlasSeedData.countries.forEach { country ->
            country.linkedFactIds.forEach { factId ->
                assertTrue("Invalid country link $factId in ${country.id}", factId in allFactIds)
            }
        }
        assertTrue(AtlasSeedData.search("ایران").any { it.id == "iran" })

        // Space checks: all 12 objects present
        val expectedSpaceIds = setOf(
            "sun", "mercury", "venus", "earth", "mars", "jupiter",
            "saturn", "uranus", "neptune", "moon", "stars", "galaxies",
        )
        assertEquals(expectedSpaceIds, SpaceSeedData.bodies.map { it.id }.toSet())
        SpaceSeedData.bodies.forEach { body ->
            body.linkedFactIds.forEach { factId ->
                assertTrue("Invalid space link $factId in ${body.id}", factId in allFactIds)
            }
        }

        // Infographics checks: all 10 types covered
        assertEquals(InfographicType.entries.toSet(), InfographicSeedData.items.map { it.type }.toSet())
        InfographicSeedData.items.forEach { info ->
            info.linkedFactIds.forEach { factId ->
                assertTrue("Invalid infographic link $factId in ${info.id}", factId in allFactIds)
            }
        }
    }
}
