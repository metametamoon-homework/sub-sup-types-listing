package org.example

import Bool
import Bot
import FunType
import ListType
import Nat
import RecordType
import RefType
import Top
import Type
import VariantType
import kotlin.collections.plus

fun <T, U, R> List<T>.product(rhs: List<U>, join: (T, U) -> R): List<R> = flatMap { t -> rhs.map { u -> join(t, u) } }

fun <T> List<T>.permutations(): List<List<T>> {
    return if (isEmpty()) listOf(listOf())
    else if (size == 1) listOf(this)
    else {
        val head = first()
        val tail = subList(1, size)
        tail.permutations().flatMap { singlePerm ->
            (0..singlePerm.size).map { idx ->
                val updatedPerm = singlePerm.toMutableList()
                updatedPerm.add(idx, head)
                updatedPerm.toList()
            }
        }
    }
}

fun <T> List<T>.subsets(): List<Set<T>> {
    return if (isEmpty()) {
        listOf(setOf())
    } else if (this.size == 1) {
        listOf(setOf(), setOf(single()))
    } else {
        val head = first()
        val tail = subList(1, size)
        val tailSubsets = tail.subsets()
        tailSubsets.flatMap { singleTailSubset ->
            listOf(singleTailSubset, singleTailSubset + head)
        }
    }
}

fun List<Pair<String, List<Type>>>.unfold(): List<List<Pair<String, Type>>> =
    if (isEmpty()) listOf(listOf())
    else if (singleOrNull() != null) {
        val head = single()
        return head.second.map { listOf(head.first to it) }
    } else {
        val tail = subList(1, size)
        val head = first()
        val tailResult = tail.unfold()
        val headResult = head.second.map { head.first to it }
        headResult.product(tailResult) { a, b ->
            listOf(a) + b
        }
    }


fun Type.listUndertypes(): List<Type> {
    return when (this) {
        Bool -> listOf(Bool, Bot)
        Bot -> listOf(Bot)
        is FunType -> {
            val inputType = inputTypes.single()
            val inputSubtypes = inputType.listSupertypes()
            val outputSupertypes = retType.listUndertypes()
            inputSubtypes.product(outputSupertypes) { l, r -> FunType(listOf(l), r) } + listOf(Bot)
        }

        is ListType -> elementType.listUndertypes().map { ListType(it) } + listOf(Bot)
        Nat -> listOf(Nat, Bot)
        is RecordType -> error("")

        is RefType -> listOf(this, Bot) // technically wrong, but ok for the task at hand, as we only take ref of records/variants with one param without nesting
        Top -> listOf(Top, Bot)
        is VariantType -> {
            val fieldsList = fields.toList()
            val fieldSubsets = fieldsList.subsets().map { it.toList() }
            val fieldSubsetsWithPerms = fieldSubsets.flatMap { singleFieldSubset ->
                singleFieldSubset.permutations()
            }
            val result = fieldSubsetsWithPerms.flatMap { singleFieldSubset ->
                val possibilities =
                    singleFieldSubset.map { (fieldName, fieldType) -> fieldName to fieldType.listUndertypes() }
                val superTypeFields = possibilities.unfold()
                superTypeFields
            }
            result.map { VariantType(it.toMap()) } + listOf(Bot)
        }
    }
}

fun Type.listSupertypes(): List<Type> {
    return when (this) {
        Bool -> listOf(Bool, Top)
        Bot -> listOf(Bot, Top)
        is FunType -> {
            val inputType = inputTypes.single()
            val inputSubtypes = inputType.listUndertypes()
            val outputSupertypes = this.retType.listSupertypes()
            inputSubtypes.product(outputSupertypes) { l, r -> FunType(listOf(l), r) } + listOf(Top)
        }

        is ListType -> elementType.listSupertypes().map { ListType(it) } + listOf(Top)
        Nat -> listOf(Nat, Top)
        is RecordType -> {
            val fieldsList = fields.toList()
            val fieldSubsets = fieldsList.subsets().map { it.toList() }
            val fieldSubsetsWithPerms = fieldSubsets.flatMap { singleFieldSubset ->
                singleFieldSubset.permutations()
            }
            val result = fieldSubsetsWithPerms.flatMap { singleFieldSubset ->
                val possibilities =
                    singleFieldSubset.map { (fieldName, fieldType) -> fieldName to fieldType.listSupertypes() }
                val superTypeFields = possibilities.unfold()
                superTypeFields
            }
            result.map { RecordType(it.toMap()) } + listOf(Top)
        }

        is RefType -> listOf(this, Top) // technically wrong, but ok for the task at hand, as we only take ref of records/variants with one param without nesting
        Top -> listOf(Top)
        is VariantType -> error("")
    }
}

fun main() {
    val type1 = FunType(
        listOf(
            RecordType(
                mapOf(
                    "a" to FunType(
                        listOf(VariantType(mapOf("b" to Nat))),
                        Nat
                    )
                )
            )
        ),
        VariantType(mapOf("e" to VariantType(mapOf("f" to Bool))))
    )

    val type2 = FunType(
        listOf(ListType(RecordType(mapOf("a" to Nat, "b" to Bool)))),
        ListType(VariantType(mapOf("a" to Nat, "b" to Nat)))
    )

    val type3 = funType(
        funType(
            VariantType(
                mapOf(
                    "a" to RefType(funType(VariantType(mapOf("b" to Top)), Bot))
                )
            ),
            Top
        ),
        Bot
    )
    printSubtypes(type1)
    printSubtypes(type2)
    printSubtypes(type3)
}

private fun funType(inputType: Type, retType: Type) = FunType(listOf(inputType), retType)

private fun printSubtypes(typeUnderTest: FunType) {
    println(typeUnderTest.prettyPrint())
    val type1Subtypes = typeUnderTest.listUndertypes()
    println("${type1Subtypes.size} types:")
    println(type1Subtypes.withIndex().joinToString("\n") { (idx, type) ->"    " + "${idx + 1}" + ") " + type.prettyPrint() })
    println()
}
