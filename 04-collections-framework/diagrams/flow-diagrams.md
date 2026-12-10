# Collections — Concept Maps

## HashMap lookup
lookup key
  -> compute hash
  -> select table bucket
  -> if empty, return not found
  -> otherwise compare hash and key equality
  -> return matching value or inspect next node/tree branch

## ArrayList append
append element
  -> check capacity
  -> if space exists, store reference
  -> otherwise allocate larger array
  -> copy old references
  -> store new reference

## Iterator mutation
iterator.next()
  -> inspect current element
  -> iterator.remove()
  -> continue iteration

Using collection.remove directly during iteration may trigger fail-fast detection. Exact detection timing is implementation-dependent.
