package com.besha.shinobihub.feature.profile.presentation

import com.besha.shinobihub.core.ui.mvi.toViewState
import com.besha.shinobihub.core.domain.util.map
import com.besha.shinobihub.core.domain.usecase.LogoutUseCase
import android.content.Context
import com.besha.shinobihub.core.domain.repository.SessionRepository
import com.besha.shinobihub.core.domain.usecase.GetAccountUseCase
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.google.firebase.messaging.FirebaseMessaging
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow

@HiltViewModel
class ProfileViewModel
    @Inject
    constructor(
        private val getAccountUseCase: GetAccountUseCase,
        private val logoutUseCase: LogoutUseCase,
        private val sessionManager: SessionRepository,
    ) : MVIBaseViewModel<ProfileAction, ProfileResult, ProfileViewState>() {
        override val defaultViewState: ProfileViewState
            get() = ProfileViewState()

        override fun handleAction(action: ProfileAction): Flow<ProfileResult> =
            flow {
                when (action) {
                    is ProfileAction.GetAccount -> {
                        handleGetAccount(this)
                    }

                    is ProfileAction.LogOut -> {
                        emit(ProfileResult.LoggedOut(logoutUseCase().map { true }.toViewState()))
                    }

                    is ProfileAction.GetNotifications -> {
                        handleToggleNotifications(
                            this,
                            sessionManager.getNotification().firstOrNull(),
                            action.context,
                        )
                    }

                    is ProfileAction.ToggleNotifications -> {
                        handleToggleNotifications(this, action.notification, action.context)
                        sessionManager.saveNotification(action.notification)
                    }
                }
            }

        private suspend fun handleToggleNotifications(
            flowCollector: FlowCollector<ProfileResult>,
            notification: Boolean?,
            context: Context,
        ) {
            if (notification != null) {
                flowCollector.emit(ProfileResult.NotificationToggle(notification))
                if (notification) {
                    FirebaseMessaging.getInstance().subscribeToTopic("trending_movies")
                } else {
                    FirebaseMessaging.getInstance().unsubscribeFromTopic("trending_movies")
                }
            }
        }

        private suspend fun handleGetAccount(flowCollector: FlowCollector<ProfileResult>) {
            flowCollector.emit(ProfileResult.AccountLoaded(getAccountUseCase().toViewState()))
        }
    }
