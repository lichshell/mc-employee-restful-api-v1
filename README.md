&#7141; Prerequisites :
> <u>Containers : </u>
>> Employee API (Spring boot) - core data source
>> grafana/tempo:2.8.0             
>> grafana/grafana:12.1.1          
>> grafana/alloy:v1.10.0           
>> grafana/loki:3.5.0              
>> prom/prometheus:v3.5.0          
>> gcr.io/cadvisor/cadvisor:v0.52.1

&#9965; Application :

> A simple observability playground built using a Spring Boot application, Grafana stack, Prometheus and cAdvisor.
> The playground demonstrates end-to-end observability by generating and collecting application logs, distributed 
> traces and metrics, enabling monitoring, visualisation and troubleshooting through Grafana.

Key Implementations : 

1. OpenTelemetry tracing in Spring Boot. 
2. Trace ID and Span ID in Log4j2.	     
3. Prometheus metrics.	                 
4. Grafana correlation. 

Loki Data source :
<div align="center">
  <img src="pics/drilleddown-Logs-from-loki.jpg" width="95%" alt="bg" />
</div>

Tempo Data source :
<div align="center">
  <img src="pics/drilldown-traces-from-tempo.jpg" width="95%" alt="bg" />
</div>
Status : ☘️ In progress 
