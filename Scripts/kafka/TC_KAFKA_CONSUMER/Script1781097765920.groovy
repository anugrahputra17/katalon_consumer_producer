import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.apache.kafka.common.TopicPartition
import java.time.Duration

Properties props = new Properties()
props.put("bootstrap.servers", "d8km84v7r37n5c2ja1jg.any.us-east-1.mpx.prd.cloud.redpanda.com:9092")
props.put("security.protocol", "SASL_SSL")
props.put("sasl.mechanism", "SCRAM-SHA-256")
props.put("sasl.jaas.config", "org.apache.kafka.common.security.scram.ScramLoginModule required username='putra' password='nGyDOEzCLULjlUzwsbAbjGfh3T2dhr';")
props.put("group.id", "order-consumer-group")
props.put("auto.offset.reset", "earliest")
props.put("enable.auto.commit", "false")
props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")

KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)

TopicPartition partition = new TopicPartition("order-events", 0)
consumer.assign([partition])
consumer.seekToBeginning([partition])

ConsumerRecords<String, String> records = consumer.poll(Duration.ofSeconds(30))

assert records.count() > 0 : "No messages received"

for (ConsumerRecord<String, String> record : records) {
    println "offset: " + record.offset() + " | key: " + record.key() + " | value: " + record.value()
    assert record.value() != null && !record.value().isEmpty()
}

consumer.close()