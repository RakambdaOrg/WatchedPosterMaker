package fr.rakambda.watchedpostermaker.util

import tools.jackson.core.JsonParser
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.ValueDeserializer
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneId.systemDefault
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter.ISO_DATE_TIME

object JacksonUtils {
    object ISO8601ZonedDateTimeDeserializer : ValueDeserializer<ZonedDateTime>() {
        override fun deserialize(jsonParser: JsonParser, ctxt: DeserializationContext): ZonedDateTime {
            return ZonedDateTime.parse(jsonParser.valueAsString, ISO_DATE_TIME).withZoneSameInstant(systemDefault());
        }
    }

    object SQLTimestampDeserializer : ValueDeserializer<ZonedDateTime>() {
        override fun deserialize(jsonParser: JsonParser, ctxt: DeserializationContext): ZonedDateTime {
            return ZonedDateTime.ofInstant(Instant.ofEpochSecond(jsonParser.valueAsLong), ZoneId.of("UTC")).withZoneSameInstant(systemDefault())
        }
    }
}