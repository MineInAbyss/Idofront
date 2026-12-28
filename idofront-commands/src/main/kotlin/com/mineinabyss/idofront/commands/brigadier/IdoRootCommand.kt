package com.mineinabyss.idofront.commands.brigadier

import com.mojang.brigadier.builder.LiteralArgumentBuilder
import io.papermc.paper.command.brigadier.CommandSourceStack
import io.papermc.paper.command.brigadier.Commands
import org.bukkit.plugin.Plugin

@Annotations
class IdoRootCommand(
    initial: LiteralArgumentBuilder<CommandSourceStack>,a
    name: String,
    description: String?,
    val aliases: List<String>,
    plugin: Plugin,
) : IdoCommand(initial, name, plugin, parentPermission = null) {
    init {
        this.description = description
    }

    fun subcommandsWhen(predicate: () -> Boolean, init: IdoRootCommand.() -> Unit) {
        val root = IdoRootCommand(Commands.literal(name), name, description, aliases, plugin)
        root.permission = permission
        val subcommands = root.apply(init).build().children.map { node ->
            val requirement = node.requirement
            node.createBuilder().apply {
                node.children.forEach { then(it) }
                requires { predicate() && requirement.test(it) }
            }.build()
        }
        edit { command -> command.apply { subcommands.forEach { then(it) } } }
    }
}
