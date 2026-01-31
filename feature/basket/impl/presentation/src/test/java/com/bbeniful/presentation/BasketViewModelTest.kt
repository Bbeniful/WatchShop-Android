package com.bbeniful.presentation

import app.cash.turbine.test
import com.bbeniful.domain.usecase.GetBasketUseCase
import com.bbeniful.domain.usecase.RemoveItemFromBasketUseCase
import com.bbeniful.domian.model.Basket
import com.bbeniful.domian.model.Watch
import com.bbeniful.presentation.mock.FakeBasketRepository
import io.kotest.core.listeners.TestListener
import io.kotest.core.spec.Spec
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

class BasketViewModelTest : StringSpec({

    lateinit var viewModel: BasketViewModel

    var watches = mutableListOf(
        Watch(
            id = 1,
            name = "Test 1",
            description = "Desc 1",
            imageRes = "",
            price = 1.0
        ),
        Watch(
            id = 2,
            name = "Test 2",
            description = "Desc 2",
            imageRes = "",
            price = 2.0
        ),
        Watch(
            id = 3,
            name = "Test 3",
            description = "Desc 3",
            imageRes = "",
            price = 3.0
        )
    )

    val basket = Basket(
        id = 1,
        items = watches,
        totalPrice = 0.0
    )

    val fakeRepo = FakeBasketRepository(initialBasket = basket)

    lateinit var getBasketUseCase: GetBasketUseCase
    lateinit var removeItemFromBasketUseCase: RemoveItemFromBasketUseCase




    val coroutineTestExtension = CoroutineTestExtension()
    extension(coroutineTestExtension)

    fun createVm(): BasketViewModel =
        BasketViewModel(
            getBasketUseCase = getBasketUseCase,
            removeItemFromBasketUseCase = removeItemFromBasketUseCase
        )

    beforeTest {
        getBasketUseCase = GetBasketUseCase(fakeRepo)
        removeItemFromBasketUseCase = RemoveItemFromBasketUseCase(fakeRepo)
    }

    "Initial state" {
        viewModel = createVm()

        viewModel.uiState.test {
            val result = awaitItem()
            result.shouldBeInstanceOf<BasketUIState.Success>()
            cancelAndIgnoreRemainingEvents()
        }
    }

    "should return with 3 items in basket" {

        viewModel = createVm()

        runTest {
            viewModel.uiState.test {
                val result = awaitItem()
                result.shouldBeInstanceOf<BasketUIState.Success>()
                result.basket shouldBe basket
            }
        }
    }

    "RemoveItem intent really removes the watch from basket" {
        val viewModel = createVm()

        val toRemove = basket.items.first()

        viewModel.uiState.test {

            val firstSuccess = awaitItem().shouldBeInstanceOf<BasketUIState.Success>()
            firstSuccess.basket?.items?.size shouldBe 3

            viewModel.setIntent(BasketIntent.RemoveItem(toRemove))

            val secondSuccess = awaitItem().shouldBeInstanceOf<BasketUIState.Success>()
            secondSuccess.basket?.items?.size shouldBe 2
            secondSuccess.basket?.items?.any { it.id == toRemove.id } shouldBe false

            cancelAndIgnoreRemainingEvents()
        }
    }
})


@OptIn(ExperimentalCoroutinesApi::class)
class CoroutineTestExtension(
    val dispatcher: TestDispatcher = StandardTestDispatcher()
) : TestListener {

    override suspend fun beforeSpec(spec: Spec) {
        Dispatchers.setMain(dispatcher)
    }

    override suspend fun afterSpec(spec: Spec) {
        Dispatchers.resetMain()
    }

}