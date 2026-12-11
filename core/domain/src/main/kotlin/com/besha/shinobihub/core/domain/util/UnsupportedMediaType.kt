package com.besha.shinobihub.core.domain.util

/** What a use case returns when asked for a media type the operation doesn't exist for. */
fun unsupportedMediaType(): DataResult<Nothing> = DataResult.Error(DataError.Local.UNSUPPORTED_MEDIA_TYPE)
