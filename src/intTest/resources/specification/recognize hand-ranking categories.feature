Feature: Recognize Poker Hand-Ranking Categories

  Scenario Outline: Recognize various hand rankings
    Given a hand with cards "<hand>"
    When the hand is evaluated
    Then the hand-ranking with the highest value should be "<description>"

    Examples:
      | hand            | description                  |
      | Jc Tc 9c 8c 7c  | jack-high straight flush     |
      | 5c 5d 5h 5s 2d  | four of a kind, fives        |
      | 6s 6h 6d Kc Kh  | full house, sixes over kings |
      | Jd 9d 8d 4d 3d  | jack-high flush              |
      | 10d 9s 8h 7d 6c | ten-high straight            |
      | Qc Qs Qh 9H 2S  | trip queens                  |
      | Jh Js 3c 3s 2h  | two pair, jacks over threes  |
