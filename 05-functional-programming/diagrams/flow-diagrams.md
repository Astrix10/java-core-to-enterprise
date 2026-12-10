# Functional Java — Concept Maps

## Stream pipeline
Source
  -> intermediate filter
  -> intermediate map
  -> intermediate sorted
  -> terminal collect
  -> result

Intermediate stages are lazy; the terminal operation starts evaluation.

## Grouping collector
Stream of orders
  -> classify each order by status
  -> create a map bucket for each status
  -> accumulate orders into the bucket
  -> Map<Status,List<Order>>

## Parallel reduction
Source
  -> split into partitions
  -> partial reductions
  -> combine partial results
  -> final result

Parallel reduction requires an associative, contract-compliant combination operation.
