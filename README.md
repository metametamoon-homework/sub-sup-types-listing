# To run:

```
./gradlew run
```

# Output:

```
fn({a : fn(<| b : Nat |>) -> Nat}) -> <| e : <| f : Bool |> |>
67 types:
    1) fn({}) -> <|  |>
    2) fn({}) -> <| e : <|  |> |>
    3) fn({}) -> <| e : <| f : Bool |> |>
    4) fn({}) -> <| e : <| f : Bot |> |>
    5) fn({}) -> <| e : Bot |>
    6) fn({}) -> Bot
    7) fn({a : fn(<|  |>) -> Nat}) -> <|  |>
    8) fn({a : fn(<|  |>) -> Nat}) -> <| e : <|  |> |>
    9) fn({a : fn(<|  |>) -> Nat}) -> <| e : <| f : Bool |> |>
    10) fn({a : fn(<|  |>) -> Nat}) -> <| e : <| f : Bot |> |>
    11) fn({a : fn(<|  |>) -> Nat}) -> <| e : Bot |>
    12) fn({a : fn(<|  |>) -> Nat}) -> Bot
    13) fn({a : fn(<|  |>) -> Top}) -> <|  |>
    14) fn({a : fn(<|  |>) -> Top}) -> <| e : <|  |> |>
    15) fn({a : fn(<|  |>) -> Top}) -> <| e : <| f : Bool |> |>
    16) fn({a : fn(<|  |>) -> Top}) -> <| e : <| f : Bot |> |>
    17) fn({a : fn(<|  |>) -> Top}) -> <| e : Bot |>
    18) fn({a : fn(<|  |>) -> Top}) -> Bot
    19) fn({a : fn(<| b : Nat |>) -> Nat}) -> <|  |>
    20) fn({a : fn(<| b : Nat |>) -> Nat}) -> <| e : <|  |> |>
    21) fn({a : fn(<| b : Nat |>) -> Nat}) -> <| e : <| f : Bool |> |>
    22) fn({a : fn(<| b : Nat |>) -> Nat}) -> <| e : <| f : Bot |> |>
    23) fn({a : fn(<| b : Nat |>) -> Nat}) -> <| e : Bot |>
    24) fn({a : fn(<| b : Nat |>) -> Nat}) -> Bot
    25) fn({a : fn(<| b : Nat |>) -> Top}) -> <|  |>
    26) fn({a : fn(<| b : Nat |>) -> Top}) -> <| e : <|  |> |>
    27) fn({a : fn(<| b : Nat |>) -> Top}) -> <| e : <| f : Bool |> |>
    28) fn({a : fn(<| b : Nat |>) -> Top}) -> <| e : <| f : Bot |> |>
    29) fn({a : fn(<| b : Nat |>) -> Top}) -> <| e : Bot |>
    30) fn({a : fn(<| b : Nat |>) -> Top}) -> Bot
    31) fn({a : fn(<| b : Bot |>) -> Nat}) -> <|  |>
    32) fn({a : fn(<| b : Bot |>) -> Nat}) -> <| e : <|  |> |>
    33) fn({a : fn(<| b : Bot |>) -> Nat}) -> <| e : <| f : Bool |> |>
    34) fn({a : fn(<| b : Bot |>) -> Nat}) -> <| e : <| f : Bot |> |>
    35) fn({a : fn(<| b : Bot |>) -> Nat}) -> <| e : Bot |>
    36) fn({a : fn(<| b : Bot |>) -> Nat}) -> Bot
    37) fn({a : fn(<| b : Bot |>) -> Top}) -> <|  |>
    38) fn({a : fn(<| b : Bot |>) -> Top}) -> <| e : <|  |> |>
    39) fn({a : fn(<| b : Bot |>) -> Top}) -> <| e : <| f : Bool |> |>
    40) fn({a : fn(<| b : Bot |>) -> Top}) -> <| e : <| f : Bot |> |>
    41) fn({a : fn(<| b : Bot |>) -> Top}) -> <| e : Bot |>
    42) fn({a : fn(<| b : Bot |>) -> Top}) -> Bot
    43) fn({a : fn(Bot) -> Nat}) -> <|  |>
    44) fn({a : fn(Bot) -> Nat}) -> <| e : <|  |> |>
    45) fn({a : fn(Bot) -> Nat}) -> <| e : <| f : Bool |> |>
    46) fn({a : fn(Bot) -> Nat}) -> <| e : <| f : Bot |> |>
    47) fn({a : fn(Bot) -> Nat}) -> <| e : Bot |>
    48) fn({a : fn(Bot) -> Nat}) -> Bot
    49) fn({a : fn(Bot) -> Top}) -> <|  |>
    50) fn({a : fn(Bot) -> Top}) -> <| e : <|  |> |>
    51) fn({a : fn(Bot) -> Top}) -> <| e : <| f : Bool |> |>
    52) fn({a : fn(Bot) -> Top}) -> <| e : <| f : Bot |> |>
    53) fn({a : fn(Bot) -> Top}) -> <| e : Bot |>
    54) fn({a : fn(Bot) -> Top}) -> Bot
    55) fn({a : Top}) -> <|  |>
    56) fn({a : Top}) -> <| e : <|  |> |>
    57) fn({a : Top}) -> <| e : <| f : Bool |> |>
    58) fn({a : Top}) -> <| e : <| f : Bot |> |>
    59) fn({a : Top}) -> <| e : Bot |>
    60) fn({a : Top}) -> Bot
    61) fn(Top) -> <|  |>
    62) fn(Top) -> <| e : <|  |> |>
    63) fn(Top) -> <| e : <| f : Bool |> |>
    64) fn(Top) -> <| e : <| f : Bot |> |>
    65) fn(Top) -> <| e : Bot |>
    66) fn(Top) -> Bot
    67) Bot

fn([{a : Nat, b : Bool}]) -> [<| a : Nat, b : Nat |>]
226 types:
    1) fn([{}]) -> [<|  |>]
    2) fn([{}]) -> [<| a : Nat |>]
    3) fn([{}]) -> [<| a : Bot |>]
    4) fn([{}]) -> [<| b : Nat |>]
    5) fn([{}]) -> [<| b : Bot |>]
    6) fn([{}]) -> [<| b : Nat, a : Nat |>]
    7) fn([{}]) -> [<| b : Nat, a : Bot |>]
    8) fn([{}]) -> [<| b : Bot, a : Nat |>]
    9) fn([{}]) -> [<| b : Bot, a : Bot |>]
    10) fn([{}]) -> [<| a : Nat, b : Nat |>]
    11) fn([{}]) -> [<| a : Nat, b : Bot |>]
    12) fn([{}]) -> [<| a : Bot, b : Nat |>]
    13) fn([{}]) -> [<| a : Bot, b : Bot |>]
    14) fn([{}]) -> [Bot]
    15) fn([{}]) -> Bot
    16) fn([{a : Nat}]) -> [<|  |>]
    17) fn([{a : Nat}]) -> [<| a : Nat |>]
    18) fn([{a : Nat}]) -> [<| a : Bot |>]
    19) fn([{a : Nat}]) -> [<| b : Nat |>]
    20) fn([{a : Nat}]) -> [<| b : Bot |>]
    21) fn([{a : Nat}]) -> [<| b : Nat, a : Nat |>]
    22) fn([{a : Nat}]) -> [<| b : Nat, a : Bot |>]
    23) fn([{a : Nat}]) -> [<| b : Bot, a : Nat |>]
    24) fn([{a : Nat}]) -> [<| b : Bot, a : Bot |>]
    25) fn([{a : Nat}]) -> [<| a : Nat, b : Nat |>]
    26) fn([{a : Nat}]) -> [<| a : Nat, b : Bot |>]
    27) fn([{a : Nat}]) -> [<| a : Bot, b : Nat |>]
    28) fn([{a : Nat}]) -> [<| a : Bot, b : Bot |>]
    29) fn([{a : Nat}]) -> [Bot]
    30) fn([{a : Nat}]) -> Bot
    31) fn([{a : Top}]) -> [<|  |>]
    32) fn([{a : Top}]) -> [<| a : Nat |>]
    33) fn([{a : Top}]) -> [<| a : Bot |>]
    34) fn([{a : Top}]) -> [<| b : Nat |>]
    35) fn([{a : Top}]) -> [<| b : Bot |>]
    36) fn([{a : Top}]) -> [<| b : Nat, a : Nat |>]
    37) fn([{a : Top}]) -> [<| b : Nat, a : Bot |>]
    38) fn([{a : Top}]) -> [<| b : Bot, a : Nat |>]
    39) fn([{a : Top}]) -> [<| b : Bot, a : Bot |>]
    40) fn([{a : Top}]) -> [<| a : Nat, b : Nat |>]
    41) fn([{a : Top}]) -> [<| a : Nat, b : Bot |>]
    42) fn([{a : Top}]) -> [<| a : Bot, b : Nat |>]
    43) fn([{a : Top}]) -> [<| a : Bot, b : Bot |>]
    44) fn([{a : Top}]) -> [Bot]
    45) fn([{a : Top}]) -> Bot
    46) fn([{b : Bool}]) -> [<|  |>]
    47) fn([{b : Bool}]) -> [<| a : Nat |>]
    48) fn([{b : Bool}]) -> [<| a : Bot |>]
    49) fn([{b : Bool}]) -> [<| b : Nat |>]
    50) fn([{b : Bool}]) -> [<| b : Bot |>]
    51) fn([{b : Bool}]) -> [<| b : Nat, a : Nat |>]
    52) fn([{b : Bool}]) -> [<| b : Nat, a : Bot |>]
    53) fn([{b : Bool}]) -> [<| b : Bot, a : Nat |>]
    54) fn([{b : Bool}]) -> [<| b : Bot, a : Bot |>]
    55) fn([{b : Bool}]) -> [<| a : Nat, b : Nat |>]
    56) fn([{b : Bool}]) -> [<| a : Nat, b : Bot |>]
    57) fn([{b : Bool}]) -> [<| a : Bot, b : Nat |>]
    58) fn([{b : Bool}]) -> [<| a : Bot, b : Bot |>]
    59) fn([{b : Bool}]) -> [Bot]
    60) fn([{b : Bool}]) -> Bot
    61) fn([{b : Top}]) -> [<|  |>]
    62) fn([{b : Top}]) -> [<| a : Nat |>]
    63) fn([{b : Top}]) -> [<| a : Bot |>]
    64) fn([{b : Top}]) -> [<| b : Nat |>]
    65) fn([{b : Top}]) -> [<| b : Bot |>]
    66) fn([{b : Top}]) -> [<| b : Nat, a : Nat |>]
    67) fn([{b : Top}]) -> [<| b : Nat, a : Bot |>]
    68) fn([{b : Top}]) -> [<| b : Bot, a : Nat |>]
    69) fn([{b : Top}]) -> [<| b : Bot, a : Bot |>]
    70) fn([{b : Top}]) -> [<| a : Nat, b : Nat |>]
    71) fn([{b : Top}]) -> [<| a : Nat, b : Bot |>]
    72) fn([{b : Top}]) -> [<| a : Bot, b : Nat |>]
    73) fn([{b : Top}]) -> [<| a : Bot, b : Bot |>]
    74) fn([{b : Top}]) -> [Bot]
    75) fn([{b : Top}]) -> Bot
    76) fn([{b : Bool, a : Nat}]) -> [<|  |>]
    77) fn([{b : Bool, a : Nat}]) -> [<| a : Nat |>]
    78) fn([{b : Bool, a : Nat}]) -> [<| a : Bot |>]
    79) fn([{b : Bool, a : Nat}]) -> [<| b : Nat |>]
    80) fn([{b : Bool, a : Nat}]) -> [<| b : Bot |>]
    81) fn([{b : Bool, a : Nat}]) -> [<| b : Nat, a : Nat |>]
    82) fn([{b : Bool, a : Nat}]) -> [<| b : Nat, a : Bot |>]
    83) fn([{b : Bool, a : Nat}]) -> [<| b : Bot, a : Nat |>]
    84) fn([{b : Bool, a : Nat}]) -> [<| b : Bot, a : Bot |>]
    85) fn([{b : Bool, a : Nat}]) -> [<| a : Nat, b : Nat |>]
    86) fn([{b : Bool, a : Nat}]) -> [<| a : Nat, b : Bot |>]
    87) fn([{b : Bool, a : Nat}]) -> [<| a : Bot, b : Nat |>]
    88) fn([{b : Bool, a : Nat}]) -> [<| a : Bot, b : Bot |>]
    89) fn([{b : Bool, a : Nat}]) -> [Bot]
    90) fn([{b : Bool, a : Nat}]) -> Bot
    91) fn([{b : Bool, a : Top}]) -> [<|  |>]
    92) fn([{b : Bool, a : Top}]) -> [<| a : Nat |>]
    93) fn([{b : Bool, a : Top}]) -> [<| a : Bot |>]
    94) fn([{b : Bool, a : Top}]) -> [<| b : Nat |>]
    95) fn([{b : Bool, a : Top}]) -> [<| b : Bot |>]
    96) fn([{b : Bool, a : Top}]) -> [<| b : Nat, a : Nat |>]
    97) fn([{b : Bool, a : Top}]) -> [<| b : Nat, a : Bot |>]
    98) fn([{b : Bool, a : Top}]) -> [<| b : Bot, a : Nat |>]
    99) fn([{b : Bool, a : Top}]) -> [<| b : Bot, a : Bot |>]
    100) fn([{b : Bool, a : Top}]) -> [<| a : Nat, b : Nat |>]
    101) fn([{b : Bool, a : Top}]) -> [<| a : Nat, b : Bot |>]
    102) fn([{b : Bool, a : Top}]) -> [<| a : Bot, b : Nat |>]
    103) fn([{b : Bool, a : Top}]) -> [<| a : Bot, b : Bot |>]
    104) fn([{b : Bool, a : Top}]) -> [Bot]
    105) fn([{b : Bool, a : Top}]) -> Bot
    106) fn([{b : Top, a : Nat}]) -> [<|  |>]
    107) fn([{b : Top, a : Nat}]) -> [<| a : Nat |>]
    108) fn([{b : Top, a : Nat}]) -> [<| a : Bot |>]
    109) fn([{b : Top, a : Nat}]) -> [<| b : Nat |>]
    110) fn([{b : Top, a : Nat}]) -> [<| b : Bot |>]
    111) fn([{b : Top, a : Nat}]) -> [<| b : Nat, a : Nat |>]
    112) fn([{b : Top, a : Nat}]) -> [<| b : Nat, a : Bot |>]
    113) fn([{b : Top, a : Nat}]) -> [<| b : Bot, a : Nat |>]
    114) fn([{b : Top, a : Nat}]) -> [<| b : Bot, a : Bot |>]
    115) fn([{b : Top, a : Nat}]) -> [<| a : Nat, b : Nat |>]
    116) fn([{b : Top, a : Nat}]) -> [<| a : Nat, b : Bot |>]
    117) fn([{b : Top, a : Nat}]) -> [<| a : Bot, b : Nat |>]
    118) fn([{b : Top, a : Nat}]) -> [<| a : Bot, b : Bot |>]
    119) fn([{b : Top, a : Nat}]) -> [Bot]
    120) fn([{b : Top, a : Nat}]) -> Bot
    121) fn([{b : Top, a : Top}]) -> [<|  |>]
    122) fn([{b : Top, a : Top}]) -> [<| a : Nat |>]
    123) fn([{b : Top, a : Top}]) -> [<| a : Bot |>]
    124) fn([{b : Top, a : Top}]) -> [<| b : Nat |>]
    125) fn([{b : Top, a : Top}]) -> [<| b : Bot |>]
    126) fn([{b : Top, a : Top}]) -> [<| b : Nat, a : Nat |>]
    127) fn([{b : Top, a : Top}]) -> [<| b : Nat, a : Bot |>]
    128) fn([{b : Top, a : Top}]) -> [<| b : Bot, a : Nat |>]
    129) fn([{b : Top, a : Top}]) -> [<| b : Bot, a : Bot |>]
    130) fn([{b : Top, a : Top}]) -> [<| a : Nat, b : Nat |>]
    131) fn([{b : Top, a : Top}]) -> [<| a : Nat, b : Bot |>]
    132) fn([{b : Top, a : Top}]) -> [<| a : Bot, b : Nat |>]
    133) fn([{b : Top, a : Top}]) -> [<| a : Bot, b : Bot |>]
    134) fn([{b : Top, a : Top}]) -> [Bot]
    135) fn([{b : Top, a : Top}]) -> Bot
    136) fn([{a : Nat, b : Bool}]) -> [<|  |>]
    137) fn([{a : Nat, b : Bool}]) -> [<| a : Nat |>]
    138) fn([{a : Nat, b : Bool}]) -> [<| a : Bot |>]
    139) fn([{a : Nat, b : Bool}]) -> [<| b : Nat |>]
    140) fn([{a : Nat, b : Bool}]) -> [<| b : Bot |>]
    141) fn([{a : Nat, b : Bool}]) -> [<| b : Nat, a : Nat |>]
    142) fn([{a : Nat, b : Bool}]) -> [<| b : Nat, a : Bot |>]
    143) fn([{a : Nat, b : Bool}]) -> [<| b : Bot, a : Nat |>]
    144) fn([{a : Nat, b : Bool}]) -> [<| b : Bot, a : Bot |>]
    145) fn([{a : Nat, b : Bool}]) -> [<| a : Nat, b : Nat |>]
    146) fn([{a : Nat, b : Bool}]) -> [<| a : Nat, b : Bot |>]
    147) fn([{a : Nat, b : Bool}]) -> [<| a : Bot, b : Nat |>]
    148) fn([{a : Nat, b : Bool}]) -> [<| a : Bot, b : Bot |>]
    149) fn([{a : Nat, b : Bool}]) -> [Bot]
    150) fn([{a : Nat, b : Bool}]) -> Bot
    151) fn([{a : Nat, b : Top}]) -> [<|  |>]
    152) fn([{a : Nat, b : Top}]) -> [<| a : Nat |>]
    153) fn([{a : Nat, b : Top}]) -> [<| a : Bot |>]
    154) fn([{a : Nat, b : Top}]) -> [<| b : Nat |>]
    155) fn([{a : Nat, b : Top}]) -> [<| b : Bot |>]
    156) fn([{a : Nat, b : Top}]) -> [<| b : Nat, a : Nat |>]
    157) fn([{a : Nat, b : Top}]) -> [<| b : Nat, a : Bot |>]
    158) fn([{a : Nat, b : Top}]) -> [<| b : Bot, a : Nat |>]
    159) fn([{a : Nat, b : Top}]) -> [<| b : Bot, a : Bot |>]
    160) fn([{a : Nat, b : Top}]) -> [<| a : Nat, b : Nat |>]
    161) fn([{a : Nat, b : Top}]) -> [<| a : Nat, b : Bot |>]
    162) fn([{a : Nat, b : Top}]) -> [<| a : Bot, b : Nat |>]
    163) fn([{a : Nat, b : Top}]) -> [<| a : Bot, b : Bot |>]
    164) fn([{a : Nat, b : Top}]) -> [Bot]
    165) fn([{a : Nat, b : Top}]) -> Bot
    166) fn([{a : Top, b : Bool}]) -> [<|  |>]
    167) fn([{a : Top, b : Bool}]) -> [<| a : Nat |>]
    168) fn([{a : Top, b : Bool}]) -> [<| a : Bot |>]
    169) fn([{a : Top, b : Bool}]) -> [<| b : Nat |>]
    170) fn([{a : Top, b : Bool}]) -> [<| b : Bot |>]
    171) fn([{a : Top, b : Bool}]) -> [<| b : Nat, a : Nat |>]
    172) fn([{a : Top, b : Bool}]) -> [<| b : Nat, a : Bot |>]
    173) fn([{a : Top, b : Bool}]) -> [<| b : Bot, a : Nat |>]
    174) fn([{a : Top, b : Bool}]) -> [<| b : Bot, a : Bot |>]
    175) fn([{a : Top, b : Bool}]) -> [<| a : Nat, b : Nat |>]
    176) fn([{a : Top, b : Bool}]) -> [<| a : Nat, b : Bot |>]
    177) fn([{a : Top, b : Bool}]) -> [<| a : Bot, b : Nat |>]
    178) fn([{a : Top, b : Bool}]) -> [<| a : Bot, b : Bot |>]
    179) fn([{a : Top, b : Bool}]) -> [Bot]
    180) fn([{a : Top, b : Bool}]) -> Bot
    181) fn([{a : Top, b : Top}]) -> [<|  |>]
    182) fn([{a : Top, b : Top}]) -> [<| a : Nat |>]
    183) fn([{a : Top, b : Top}]) -> [<| a : Bot |>]
    184) fn([{a : Top, b : Top}]) -> [<| b : Nat |>]
    185) fn([{a : Top, b : Top}]) -> [<| b : Bot |>]
    186) fn([{a : Top, b : Top}]) -> [<| b : Nat, a : Nat |>]
    187) fn([{a : Top, b : Top}]) -> [<| b : Nat, a : Bot |>]
    188) fn([{a : Top, b : Top}]) -> [<| b : Bot, a : Nat |>]
    189) fn([{a : Top, b : Top}]) -> [<| b : Bot, a : Bot |>]
    190) fn([{a : Top, b : Top}]) -> [<| a : Nat, b : Nat |>]
    191) fn([{a : Top, b : Top}]) -> [<| a : Nat, b : Bot |>]
    192) fn([{a : Top, b : Top}]) -> [<| a : Bot, b : Nat |>]
    193) fn([{a : Top, b : Top}]) -> [<| a : Bot, b : Bot |>]
    194) fn([{a : Top, b : Top}]) -> [Bot]
    195) fn([{a : Top, b : Top}]) -> Bot
    196) fn([Top]) -> [<|  |>]
    197) fn([Top]) -> [<| a : Nat |>]
    198) fn([Top]) -> [<| a : Bot |>]
    199) fn([Top]) -> [<| b : Nat |>]
    200) fn([Top]) -> [<| b : Bot |>]
    201) fn([Top]) -> [<| b : Nat, a : Nat |>]
    202) fn([Top]) -> [<| b : Nat, a : Bot |>]
    203) fn([Top]) -> [<| b : Bot, a : Nat |>]
    204) fn([Top]) -> [<| b : Bot, a : Bot |>]
    205) fn([Top]) -> [<| a : Nat, b : Nat |>]
    206) fn([Top]) -> [<| a : Nat, b : Bot |>]
    207) fn([Top]) -> [<| a : Bot, b : Nat |>]
    208) fn([Top]) -> [<| a : Bot, b : Bot |>]
    209) fn([Top]) -> [Bot]
    210) fn([Top]) -> Bot
    211) fn(Top) -> [<|  |>]
    212) fn(Top) -> [<| a : Nat |>]
    213) fn(Top) -> [<| a : Bot |>]
    214) fn(Top) -> [<| b : Nat |>]
    215) fn(Top) -> [<| b : Bot |>]
    216) fn(Top) -> [<| b : Nat, a : Nat |>]
    217) fn(Top) -> [<| b : Nat, a : Bot |>]
    218) fn(Top) -> [<| b : Bot, a : Nat |>]
    219) fn(Top) -> [<| b : Bot, a : Bot |>]
    220) fn(Top) -> [<| a : Nat, b : Nat |>]
    221) fn(Top) -> [<| a : Nat, b : Bot |>]
    222) fn(Top) -> [<| a : Bot, b : Nat |>]
    223) fn(Top) -> [<| a : Bot, b : Bot |>]
    224) fn(Top) -> [Bot]
    225) fn(Top) -> Bot
    226) Bot

fn(fn(<| a : &fn(<| b : Top |>) -> Bot |>) -> Top) -> Bot
6 types:
    1) fn(fn(<|  |>) -> Top) -> Bot
    2) fn(fn(<| a : &fn(<| b : Top |>) -> Bot |>) -> Top) -> Bot
    3) fn(fn(<| a : Bot |>) -> Top) -> Bot
    4) fn(fn(Bot) -> Top) -> Bot
    5) fn(Top) -> Bot
    6) Bot
```