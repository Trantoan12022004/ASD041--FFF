package com.example.asd041getfffdailydiamondsguide2.data.repository

import android.content.Context
import com.example.asd041getfffdailydiamondsguide2.R
import com.example.asd041getfffdailydiamondsguide2.domain.model.Emotes
import com.example.asd041getfffdailydiamondsguide2.domain.model.GuideCategory
import com.example.asd041getfffdailydiamondsguide2.domain.model.Rank
import com.example.asd041getfffdailydiamondsguide2.domain.model.Tips

class CategoryRepository(private val context: Context) {
    fun getCategories(): List<GuideCategory> {
        return listOf(
            GuideCategory("emotes", context.getString(R.string.cat_emotes), context.getString(R.string.desc_emotes), R.drawable.rectangle2),
            GuideCategory("pets", context.getString(R.string.cat_pets), context.getString(R.string.desc_pets), R.drawable.rectangle2),
            GuideCategory("bundles", context.getString(R.string.cat_bundles), context.getString(R.string.desc_bundles), R.drawable.rectangle2),
            GuideCategory("tips", context.getString(R.string.cat_tips), context.getString(R.string.desc_tips), R.drawable.rectangle2),
            GuideCategory("weapons", context.getString(R.string.cat_weapons), context.getString(R.string.desc_weapons), R.drawable.rectangle2),
            GuideCategory("vehicles", context.getString(R.string.cat_vehicles), context.getString(R.string.desc_vehicles), R.drawable.rectangle2),
            GuideCategory("characters", context.getString(R.string.cat_character), context.getString(R.string.desc_character), R.drawable.rectangle2),
            GuideCategory("calculator", context.getString(R.string.cat_calculator), context.getString(R.string.desc_calculator), R.drawable.rectangle2),
            GuideCategory("parachutes", context.getString(R.string.cat_parachutes), context.getString(R.string.desc_parachutes), R.drawable.rectangle2)
        )
    }

    fun getEmotes(): List<Emotes> {
        return listOf(
            Emotes(
                id = "1",
                title = "Blazing Victory",
                description = "A fiery spirit bursting with energy! This emote captures the thrill of victory and the unstoppable momentum of a champion on the rise.",
                R.drawable.rectangle2
            ),
            Emotes(
                id = "2",
                title = "Inner Peace",
                description = "Cool, calm, and collected. Channel your inner zen master with this serene emote that radiates peace and tranquility in any chat.",
                R.drawable.rectangle2
            ),
            Emotes(
                id = "3",
                title = "LOL Explosion",
                description = "When words aren't enough, let this explosive laugh emote do the talking. Perfect for those moments that are just too funny to handle.",
                R.drawable.rectangle2
            ),
            Emotes(
                id = "4",
                title = "Heartfelt Hug",
                description = "Show your love and appreciation with this heartfelt emote. A warm embrace wrapped in pixels, spreading positivity wherever it goes.",
                R.drawable.rectangle2
            ),
            Emotes(
                id = "5",
                title = "Shadow Mystery",
                description = "Mystery and intrigue await. This enigmatic emote keeps everyone guessing — use it when you have a secret plan up your sleeve.",
                R.drawable.rectangle2
            )
        )
    }

    fun getRanks(): List<Rank> {
        return listOf(
            Rank(id = "1", title = "BRONZE", R.drawable.image3),
            Rank(id = "2", title = "SILVER", R.drawable.image3),
            Rank(id = "3", title = "GOLD", R.drawable.image3),
            Rank(id = "4", title = "PLATINUM", R.drawable.image3),
            Rank(id = "5", title = "DIAMOND", R.drawable.image3),
            Rank(id = "6", title = "HEROIC", R.drawable.image3),
            Rank(id = "7", title = "GRAND MASTER", R.drawable.image3)
        )
    }

    fun getTipsTricks(): List<Tips> {
        return listOf(
            Tips(
                id = "1",
                title = "Choose the correct landing point",
                description = "Landing in less crowded areas gives you time to loot safely. Avoid hot zones if you're new to the map.",
                R.drawable.image14
            ),
            Tips(
                id = "2",
                title = "Master recoil control",
                description = "Practice controlling weapon recoil in training mode. Pull down slightly while spraying to keep bullets on target.",
                R.drawable.image14
            ),
            Tips(
                id = "3",
                title = "Use headphones for footsteps",
                description = "Sound is crucial in battle royale. Wearing headphones lets you detect enemy footsteps and gunshots directionally.",
                R.drawable.image14
            ),
            Tips(
                id = "4",
                title = "Always keep moving",
                description = "Standing still makes you an easy target for snipers. Keep strafing and jumping during fights to avoid getting hit.",
                R.drawable.image14
            ),
            Tips(
                id = "5",
                title = "Prioritize high ground",
                description = "Positioning on elevated terrain gives you a tactical advantage with better visibility and harder angles for enemies.",
                R.drawable.image14
            ),
            Tips(
                id = "6",
                title = "Manage your inventory wisely",
                description = "Carry a balanced loadout: one close-range and one long-range weapon. Don't hoard unnecessary items.",
                R.drawable.image14
            ),
            Tips(
                id = "7",
                title = "Use vehicles strategically",
                description = "Vehicles are great for rotating fast but make you a loud target. Use them to escape the zone, not to rush enemies.",
                R.drawable.image14
            ),
            Tips(
                id = "8",
                title = "Play the zone edge",
                description = "Stay near the edge of the safe zone and move inward gradually. This reduces the chance of getting ambushed from behind.",
                R.drawable.image14
            ),
            Tips(
                id = "9",
                title = "Communicate with your squad",
                description = "Use pings and voice chat to share enemy positions, loot requests, and rotation plans with your teammates.",
                R.drawable.image14
            )
        )
    }
}